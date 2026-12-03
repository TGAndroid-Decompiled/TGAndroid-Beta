package defpackage;

import android.graphics.Bitmap;
public final class ut4 implements vu4 {
    public final byte a;
    public final Object b;

    public ut4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yt4 yt4Var = (yt4) obj2;
                m7c m7cVar = (m7c) obj;
                if (m7cVar == null) {
                    return null;
                }
                if ((yt4Var.b & 2048) != 0 && im2.e(m7cVar.g)) {
                    return null;
                }
                return m7cVar;
            case 1:
                am7 am7Var = (am7) obj2;
                m7c m7cVar2 = (m7c) obj;
                if (m7cVar2 == null) {
                    return null;
                }
                if ((am7Var.b & 1024) != 0 && im2.e(m7cVar2.g)) {
                    return null;
                }
                return m7cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                es5 es5Var = (es5) ((dm4) obj2).c;
                if (es5Var.a(Math.max(height, width))) {
                    if (es5Var.a(height)) {
                        height--;
                    }
                    if (es5Var.a(width)) {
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
