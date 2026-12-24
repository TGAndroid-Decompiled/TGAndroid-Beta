package defpackage;

import android.graphics.Bitmap;
public final class jv4 implements kw4 {
    public final byte a;
    public final Object b;

    public jv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nv4 nv4Var = (nv4) obj2;
                oec oecVar = (oec) obj;
                if (oecVar == null) {
                    return null;
                }
                if ((nv4Var.b & 2048) != 0 && bn2.e(oecVar.g)) {
                    return null;
                }
                return oecVar;
            case 1:
                qp7 qp7Var = (qp7) obj2;
                oec oecVar2 = (oec) obj;
                if (oecVar2 == null) {
                    return null;
                }
                if ((qp7Var.b & 1024) != 0 && bn2.e(oecVar2.g)) {
                    return null;
                }
                return oecVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                hv5 hv5Var = (hv5) ((fn4) obj2).c;
                if (hv5Var.a(Math.max(height, width))) {
                    if (hv5Var.a(height)) {
                        height--;
                    }
                    if (hv5Var.a(width)) {
                        width--;
                    }
                    return fz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((qd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return fz.r(bitmap2);
        }
    }
}
