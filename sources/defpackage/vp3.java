package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class vp3 {
    public static wib a(int i) {
        try {
            wib wibVar = new wib();
            pib pibVar = new pib(256.0f, 256.0f, 204.8f);
            wibVar.a.add(pibVar);
            wibVar.b.put(pibVar, new Paint(1));
            wibVar.e = 512;
            wibVar.f = 512;
            wibVar.e(i, null, 0.65f, false);
            return wibVar;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    public static wib b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        wib wibVar = new wib();
        wibVar.a.add(path);
        wibVar.b.put(path, new Paint(1));
        wibVar.e = 512;
        wibVar.f = 512;
        wibVar.e(i, null, 1.0f, false);
        return wibVar;
    }

    public static wib c(float f, int i) {
        wib g = xib.g(2131624085, -65536);
        if (g != null) {
            g.e(i, null, f, false);
        }
        return g;
    }

    public static wib d(ArrayList arrayList, int i, float f, boolean z) {
        int size = arrayList.size();
        int i2 = 512;
        int i3 = 512;
        TLRPC.TL_photoPathSize tL_photoPathSize = null;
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
        wib i5 = xib.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.e(i, null, f, false);
        }
        return i5;
    }

    public static wib e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static wib f(TLRPC.Document document, int i, float f, kqb kqbVar) {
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
                        wib i6 = xib.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                        if (i6 != null) {
                            i6.e(i, kqbVar, f, false);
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
