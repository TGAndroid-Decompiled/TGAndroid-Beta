package defpackage;

import android.graphics.Bitmap;
public final class h05 implements k15 {
    public final byte a;
    public final Object b;

    public h05(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                l05 l05Var = (l05) obj2;
                dlc dlcVar = (dlc) obj;
                if (dlcVar == null) {
                    return null;
                }
                if ((l05Var.b & 2048) != 0 && gp2.f(dlcVar.g)) {
                    return null;
                }
                return dlcVar;
            case 1:
                dv7 dv7Var = (dv7) obj2;
                dlc dlcVar2 = (dlc) obj;
                if (dlcVar2 == null) {
                    return null;
                }
                if ((dv7Var.b & 1024) != 0 && gp2.f(dlcVar2.g)) {
                    return null;
                }
                return dlcVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                u06 u06Var = (u06) ((f5b) obj2).c;
                if (u06Var.a(Math.max(height, width))) {
                    if (u06Var.a(height)) {
                        height--;
                    }
                    if (u06Var.a(width)) {
                        width--;
                    }
                    return m00.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((re) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return m00.r(bitmap2);
        }
    }
}
