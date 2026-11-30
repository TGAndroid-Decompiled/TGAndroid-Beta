package defpackage;

import android.graphics.Bitmap;
public final class as4 implements bt4 {
    public final byte a;
    public final Object b;

    public as4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                es4 es4Var = (es4) obj2;
                g4c g4cVar = (g4c) obj;
                if (g4cVar == null) {
                    return null;
                }
                if ((es4Var.b & 2048) != 0 && al2.e(g4cVar.g)) {
                    return null;
                }
                return g4cVar;
            case 1:
                ij7 ij7Var = (ij7) obj2;
                g4c g4cVar2 = (g4c) obj;
                if (g4cVar2 == null) {
                    return null;
                }
                if ((ij7Var.b & 1024) != 0 && al2.e(g4cVar2.g)) {
                    return null;
                }
                return g4cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                kp5 kp5Var = (kp5) ((vn4) obj2).c;
                if (kp5Var.a(Math.max(height, width))) {
                    if (kp5Var.a(height)) {
                        height--;
                    }
                    if (kp5Var.a(width)) {
                        width--;
                    }
                    return yz.p(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((dd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return yz.p(bitmap2);
        }
    }
}
