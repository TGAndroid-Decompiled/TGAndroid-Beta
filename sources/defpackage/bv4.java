package defpackage;

import android.graphics.Bitmap;
public final class bv4 implements cw4 {
    public final byte a;
    public final Object b;

    public bv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fv4 fv4Var = (fv4) obj2;
                vbc vbcVar = (vbc) obj;
                if (vbcVar == null) {
                    return null;
                }
                if ((fv4Var.b & 2048) != 0 && dn2.e(vbcVar.g)) {
                    return null;
                }
                return vbcVar;
            case 1:
                lo7 lo7Var = (lo7) obj2;
                vbc vbcVar2 = (vbc) obj;
                if (vbcVar2 == null) {
                    return null;
                }
                if ((lo7Var.b & 1024) != 0 && dn2.e(vbcVar2.g)) {
                    return null;
                }
                return vbcVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                uu5 uu5Var = (uu5) ((xt4) obj2).c;
                if (uu5Var.a(Math.max(height, width))) {
                    if (uu5Var.a(height)) {
                        height--;
                    }
                    if (uu5Var.a(width)) {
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
