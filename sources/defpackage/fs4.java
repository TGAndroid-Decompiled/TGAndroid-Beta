package defpackage;

import android.graphics.Bitmap;
public final class fs4 implements gt4 {
    public final byte a;
    public final Object b;

    public fs4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                js4 js4Var = (js4) obj2;
                q4c q4cVar = (q4c) obj;
                if (q4cVar == null) {
                    return null;
                }
                if ((js4Var.b & 2048) != 0 && yl2.e(q4cVar.g)) {
                    return null;
                }
                return q4cVar;
            case 1:
                dk7 dk7Var = (dk7) obj2;
                q4c q4cVar2 = (q4c) obj;
                if (q4cVar2 == null) {
                    return null;
                }
                if ((dk7Var.b & 1024) != 0 && yl2.e(q4cVar2.g)) {
                    return null;
                }
                return q4cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                gq5 gq5Var = (gq5) ((pk4) obj2).c;
                if (gq5Var.a(Math.max(height, width))) {
                    if (gq5Var.a(height)) {
                        height--;
                    }
                    if (gq5Var.a(width)) {
                        width--;
                    }
                    return y00.p(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ee) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return y00.p(bitmap2);
        }
    }
}
