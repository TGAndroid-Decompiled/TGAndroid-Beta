package defpackage;

import android.graphics.Bitmap;
public final class ev4 implements fw4 {
    public final byte a;
    public final Object b;

    public ev4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                iv4 iv4Var = (iv4) obj2;
                zbc zbcVar = (zbc) obj;
                if (zbcVar == null) {
                    return null;
                }
                if ((iv4Var.b & 2048) != 0 && dn2.e(zbcVar.g)) {
                    return null;
                }
                return zbcVar;
            case 1:
                oo7 oo7Var = (oo7) obj2;
                zbc zbcVar2 = (zbc) obj;
                if (zbcVar2 == null) {
                    return null;
                }
                if ((oo7Var.b & 1024) != 0 && dn2.e(zbcVar2.g)) {
                    return null;
                }
                return zbcVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                xu5 xu5Var = (xu5) ((yt4) obj2).c;
                if (xu5Var.a(Math.max(height, width))) {
                    if (xu5Var.a(height)) {
                        height--;
                    }
                    if (xu5Var.a(width)) {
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
