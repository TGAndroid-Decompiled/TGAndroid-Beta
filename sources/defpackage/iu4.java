package defpackage;

import android.graphics.Bitmap;
public final class iu4 implements kv4 {
    public final byte a;
    public final Object b;

    public iu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mu4 mu4Var = (mu4) obj2;
                h9c h9cVar = (h9c) obj;
                if (h9cVar == null) {
                    return null;
                }
                if ((mu4Var.b & 2048) != 0 && mm2.e(h9cVar.g)) {
                    return null;
                }
                return h9cVar;
            case 1:
                sm7 sm7Var = (sm7) obj2;
                h9c h9cVar2 = (h9c) obj;
                if (h9cVar2 == null) {
                    return null;
                }
                if ((sm7Var.b & 1024) != 0 && mm2.e(h9cVar2.g)) {
                    return null;
                }
                return h9cVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                us5 us5Var = (us5) ((et4) obj2).c;
                if (us5Var.a(Math.max(height, width))) {
                    if (us5Var.a(height)) {
                        height--;
                    }
                    if (us5Var.a(width)) {
                        width--;
                    }
                    return az.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((rd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return az.r(bitmap2);
        }
    }
}
