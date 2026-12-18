package defpackage;

import android.graphics.Bitmap;
public final class ez4 implements h05 {
    public final byte a;
    public final Object b;

    public ez4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                iz4 iz4Var = (iz4) obj2;
                jkc jkcVar = (jkc) obj;
                if (jkcVar == null) {
                    return null;
                }
                if ((iz4Var.b & 2048) != 0 && go2.f(jkcVar.g)) {
                    return null;
                }
                return jkcVar;
            case 1:
                fu7 fu7Var = (fu7) obj2;
                jkc jkcVar2 = (jkc) obj;
                if (jkcVar2 == null) {
                    return null;
                }
                if ((fu7Var.b & 1024) != 0 && go2.f(jkcVar2.g)) {
                    return null;
                }
                return jkcVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                rz5 rz5Var = (rz5) ((hsa) obj2).c;
                if (rz5Var.a(Math.max(height, width))) {
                    if (rz5Var.a(height)) {
                        height--;
                    }
                    if (rz5Var.a(width)) {
                        width--;
                    }
                    return kz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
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
                return kz.r(bitmap2);
        }
    }
}
