package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class av3 {
    public static oyb a(int i) {
        try {
            oyb oybVar = new oyb();
            hyb hybVar = new hyb(256.0f, 256.0f, 204.8f);
            oybVar.a.add(hybVar);
            oybVar.b.put(hybVar, new Paint(1));
            oybVar.d = 512;
            oybVar.e = 512;
            oybVar.d(0.65f, i, null);
            return oybVar;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public static oyb b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        oyb oybVar = new oyb();
        oybVar.a.add(path);
        oybVar.b.put(path, new Paint(1));
        oybVar.d = 512;
        oybVar.e = 512;
        oybVar.d(1.0f, i, null);
        return oybVar;
    }

    public static oyb c(float f, int i) {
        oyb g = pyb.g(2131624102, -65536);
        if (g != null) {
            g.d(f, i, null);
        }
        return g;
    }

    public static oyb d(ArrayList arrayList, int i, float f, boolean z) {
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
        oyb i5 = pyb.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.d(f, i, null);
        }
        return i5;
    }

    public static oyb e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static oyb f(TLRPC.Document document, int i, float f, f6c f6cVar) {
        int i2;
        int i3;
        if (document != null) {
            int size = document.thumbs.size();
            for (int i4 = 0; i4 < size; i4++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i4);
                if (photoSize instanceof TLRPC.TL_photoPathSize) {
                    int size2 = document.attributes.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i5);
                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                            i2 = documentAttribute.w;
                            i3 = documentAttribute.h;
                            break;
                        }
                    }
                    i2 = 512;
                    i3 = 512;
                    if (i2 != 0 && i3 != 0) {
                        oyb i6 = pyb.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                        if (i6 != null) {
                            i6.d(f, i, f6cVar);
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
