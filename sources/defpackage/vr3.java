package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class vr3 {
    public static tob a(int i) {
        try {
            tob tobVar = new tob();
            mob mobVar = new mob(256.0f, 256.0f, 204.8f);
            tobVar.a.add(mobVar);
            tobVar.b.put(mobVar, new Paint(1));
            tobVar.e = 512;
            tobVar.f = 512;
            tobVar.e(i, null, 0.65f, false);
            return tobVar;
        } catch (Exception e) {
            mf4.g(e, true);
            return null;
        }
    }

    public static tob b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        tob tobVar = new tob();
        tobVar.a.add(path);
        tobVar.b.put(path, new Paint(1));
        tobVar.e = 512;
        tobVar.f = 512;
        tobVar.e(i, null, 1.0f, false);
        return tobVar;
    }

    public static tob c(float f, int i) {
        tob g = uob.g(2131624086, -65536);
        if (g != null) {
            g.e(i, null, f, false);
        }
        return g;
    }

    public static tob d(ArrayList arrayList, int i, float f, boolean z) {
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
        tob i5 = uob.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.e(i, null, f, false);
        }
        return i5;
    }

    public static tob e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static tob f(TLRPC.Document document, int i, float f, iwb iwbVar) {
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
                        tob i6 = uob.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                        if (i6 != null) {
                            i6.e(i, iwbVar, f, false);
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
