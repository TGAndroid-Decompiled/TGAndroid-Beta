package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class lr3 {
    public static ijb a(int i) {
        try {
            ijb ijbVar = new ijb();
            bjb bjbVar = new bjb(256.0f, 256.0f, 204.8f);
            ijbVar.a.add(bjbVar);
            ijbVar.b.put(bjbVar, new Paint(1));
            ijbVar.d = 512;
            ijbVar.e = 512;
            ijbVar.d(0.65f, i, null);
            return ijbVar;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static ijb b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        ijb ijbVar = new ijb();
        ijbVar.a.add(path);
        ijbVar.b.put(path, new Paint(1));
        ijbVar.d = 512;
        ijbVar.e = 512;
        ijbVar.d(1.0f, i, null);
        return ijbVar;
    }

    public static ijb c(float f, int i) {
        ijb g = jjb.g(2131624103, -65536);
        if (g != null) {
            g.d(f, i, null);
        }
        return g;
    }

    public static ijb d(ArrayList arrayList, int i, float f, boolean z) {
        int size = arrayList.size();
        int i2 = 512;
        TLRPC.TL_photoPathSize tL_photoPathSize = null;
        int i3 = 512;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i4);
            if (photoSize instanceof TLRPC.TL_photoPathSize) {
                tL_photoPathSize = (TLRPC.TL_photoPathSize) photoSize;
            } else if ((photoSize instanceof TLRPC.TL_photoSize) && z) {
                i2 = photoSize.w;
                i3 = photoSize.h;
            }
        }
        if (tL_photoPathSize == null || i2 == 0 || i3 == 0) {
            return null;
        }
        ijb i5 = jjb.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.d(f, i, null);
        }
        return i5;
    }

    public static ijb e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static ijb f(TLRPC.Document document, int i, float f, wue wueVar) {
        int i2;
        int i3;
        if (document != null) {
            int size = document.thumbs.size();
            for (int i4 = 0; i4 < size; i4++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i4);
                if (photoSize instanceof TLRPC.TL_photoPathSize) {
                    int size2 = document.attributes.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        jvb jvbVar = document.attributes.get(i5);
                        if ((jvbVar instanceof ovb) || (jvbVar instanceof qvb)) {
                            i2 = jvbVar.w;
                            i3 = jvbVar.h;
                            break;
                        }
                    }
                    i2 = 512;
                    i3 = 512;
                    if (i2 != 0 && i3 != 0) {
                        ijb i6 = jjb.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                        if (i6 != null) {
                            i6.d(f, i, wueVar);
                        }
                        return i6;
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
