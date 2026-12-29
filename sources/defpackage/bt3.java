package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class bt3 {
    public static tqb a(int i) {
        try {
            tqb tqbVar = new tqb();
            mqb mqbVar = new mqb(256.0f, 256.0f, 204.8f);
            tqbVar.a.add(mqbVar);
            tqbVar.b.put(mqbVar, new Paint(1));
            tqbVar.d = 512;
            tqbVar.e = 512;
            tqbVar.d(0.65f, i, null);
            return tqbVar;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static tqb b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        tqb tqbVar = new tqb();
        tqbVar.a.add(path);
        tqbVar.b.put(path, new Paint(1));
        tqbVar.d = 512;
        tqbVar.e = 512;
        tqbVar.d(1.0f, i, null);
        return tqbVar;
    }

    public static tqb c(float f, int i) {
        tqb g = uqb.g(2131624103, -65536);
        if (g != null) {
            g.d(f, i, null);
        }
        return g;
    }

    public static tqb d(ArrayList arrayList, int i, float f, boolean z) {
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
        tqb i5 = uqb.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.d(f, i, null);
        }
        return i5;
    }

    public static tqb e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static tqb f(TLRPC.Document document, int i, float f, ule uleVar) {
        int i2;
        int i3;
        if (document != null) {
            int size = document.thumbs.size();
            for (int i4 = 0; i4 < size; i4++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i4);
                if (photoSize instanceof TLRPC.TL_photoPathSize) {
                    int size2 = document.attributes.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        u0c u0cVar = document.attributes.get(i5);
                        if ((u0cVar instanceof z0c) || (u0cVar instanceof b1c)) {
                            i2 = u0cVar.w;
                            i3 = u0cVar.h;
                            break;
                        }
                    }
                    i2 = 512;
                    i3 = 512;
                    if (i2 != 0 && i3 != 0) {
                        tqb i6 = uqb.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                        if (i6 != null) {
                            i6.d(f, i, uleVar);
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
