package defpackage;

import android.graphics.Bitmap;
public final class cv4 implements dw4 {
    public final byte a;
    public final Object b;

    public cv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gv4 gv4Var = (gv4) obj2;
                xbc xbcVar = (xbc) obj;
                if (xbcVar == null) {
                    return null;
                }
                if ((gv4Var.b & 2048) != 0 && dn2.e(xbcVar.g)) {
                    return null;
                }
                return xbcVar;
            case 1:
                mo7 mo7Var = (mo7) obj2;
                xbc xbcVar2 = (xbc) obj;
                if (xbcVar2 == null) {
                    return null;
                }
                if ((mo7Var.b & 1024) != 0 && dn2.e(xbcVar2.g)) {
                    return null;
                }
                return xbcVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                vu5 vu5Var = (vu5) ((yt4) obj2).c;
                if (vu5Var.a(Math.max(height, width))) {
                    if (vu5Var.a(height)) {
                        height--;
                    }
                    if (vu5Var.a(width)) {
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
