package defpackage;

import android.graphics.Bitmap;
public final class eu4 implements fv4 {
    public final byte a;
    public final Object b;

    public eu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                iu4 iu4Var = (iu4) obj2;
                b9c b9cVar = (b9c) obj;
                if (b9cVar == null) {
                    return null;
                }
                if ((iu4Var.b & 2048) != 0 && im2.e(b9cVar.g)) {
                    return null;
                }
                return b9cVar;
            case 1:
                mm7 mm7Var = (mm7) obj2;
                b9c b9cVar2 = (b9c) obj;
                if (b9cVar2 == null) {
                    return null;
                }
                if ((mm7Var.b & 1024) != 0 && im2.e(b9cVar2.g)) {
                    return null;
                }
                return b9cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                ns5 ns5Var = (ns5) ((nm4) obj2).c;
                if (ns5Var.a(Math.max(height, width))) {
                    if (ns5Var.a(height)) {
                        height--;
                    }
                    if (ns5Var.a(width)) {
                        width--;
                    }
                    return vy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((md) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return vy.r(bitmap2);
        }
    }
}
