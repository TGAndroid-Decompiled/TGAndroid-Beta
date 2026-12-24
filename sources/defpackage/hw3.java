package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class hw3 {
    public static q0c a(int i) {
        try {
            q0c q0cVar = new q0c();
            j0c j0cVar = new j0c(256.0f, 256.0f, 204.8f);
            q0cVar.a.add(j0cVar);
            q0cVar.b.put(j0cVar, new Paint(1));
            q0cVar.d = 512;
            q0cVar.e = 512;
            q0cVar.d(0.65f, i, null);
            return q0cVar;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public static q0c b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        q0c q0cVar = new q0c();
        q0cVar.a.add(path);
        q0cVar.b.put(path, new Paint(1));
        q0cVar.d = 512;
        q0cVar.e = 512;
        q0cVar.d(1.0f, i, null);
        return q0cVar;
    }

    public static q0c c(float f, int i) {
        q0c g = r0c.g(2131624103, -65536);
        if (g != null) {
            g.d(f, i, null);
        }
        return g;
    }

    public static q0c d(ArrayList arrayList, int i, float f, boolean z) {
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
        q0c i5 = r0c.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.d(f, i, null);
        }
        return i5;
    }

    public static q0c e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static q0c f(TLRPC.Document document, int i, float f, h8c h8cVar) {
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
                        q0c i6 = r0c.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                        if (i6 != null) {
                            i6.d(f, i, h8cVar);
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
