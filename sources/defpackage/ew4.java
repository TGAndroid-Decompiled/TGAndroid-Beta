package defpackage;

import android.graphics.Bitmap;
public final class ew4 implements hx4 {
    public final byte a;
    public final Object b;

    public ew4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                iw4 iw4Var = (iw4) obj2;
                wze wzeVar = (wze) obj;
                if (wzeVar == null) {
                    return null;
                }
                if ((iw4Var.b & 2048) != 0 && mm2.f(wzeVar.g)) {
                    return null;
                }
                return wzeVar;
            case 1:
                pp7 pp7Var = (pp7) obj2;
                wze wzeVar2 = (wze) obj;
                if (wzeVar2 == null) {
                    return null;
                }
                if ((pp7Var.b & 1024) != 0 && mm2.f(wzeVar2.g)) {
                    return null;
                }
                return wzeVar2;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                cv5 cv5Var = (cv5) ((uk9) obj2).c;
                if (cv5Var.a(Math.max(height, width))) {
                    if (cv5Var.a(height)) {
                        height--;
                    }
                    if (cv5Var.a(width)) {
                        width--;
                    }
                    return vz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ne) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return vz.r(bitmap2);
        }
    }
}
