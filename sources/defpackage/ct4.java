package defpackage;

import android.graphics.Bitmap;
public final class ct4 implements du4 {
    public final byte a;
    public final Object b;

    public ct4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gt4 gt4Var = (gt4) obj2;
                s6c s6cVar = (s6c) obj;
                if (s6cVar == null) {
                    return null;
                }
                if ((gt4Var.b & 2048) != 0 && ul2.e(s6cVar.g)) {
                    return null;
                }
                return s6cVar;
            case 1:
                ll7 ll7Var = (ll7) obj2;
                s6c s6cVar2 = (s6c) obj;
                if (s6cVar2 == null) {
                    return null;
                }
                if ((ll7Var.b & 1024) != 0 && ul2.e(s6cVar2.g)) {
                    return null;
                }
                return s6cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                lr5 lr5Var = (lr5) ((jl4) obj2).c;
                if (lr5Var.a(Math.max(height, width))) {
                    if (lr5Var.a(height)) {
                        height--;
                    }
                    if (lr5Var.a(width)) {
                        width--;
                    }
                    return hy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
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
                return hy.r(bitmap2);
        }
    }
}
