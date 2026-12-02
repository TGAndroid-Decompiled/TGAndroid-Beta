package defpackage;

import android.graphics.Bitmap;
public final class vt4 implements wu4 {
    public final byte a;
    public final Object b;

    public vt4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zt4 zt4Var = (zt4) obj2;
                n7c n7cVar = (n7c) obj;
                if (n7cVar == null) {
                    return null;
                }
                if ((zt4Var.b & 2048) != 0 && im2.e(n7cVar.g)) {
                    return null;
                }
                return n7cVar;
            case 1:
                bm7 bm7Var = (bm7) obj2;
                n7c n7cVar2 = (n7c) obj;
                if (n7cVar2 == null) {
                    return null;
                }
                if ((bm7Var.b & 1024) != 0 && im2.e(n7cVar2.g)) {
                    return null;
                }
                return n7cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                fs5 fs5Var = (fs5) ((em4) obj2).c;
                if (fs5Var.a(Math.max(height, width))) {
                    if (fs5Var.a(height)) {
                        height--;
                    }
                    if (fs5Var.a(width)) {
                        width--;
                    }
                    return uy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ld) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return uy.r(bitmap2);
        }
    }
}
