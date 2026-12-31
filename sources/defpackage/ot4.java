package defpackage;

import android.graphics.Bitmap;
import java.util.Map;
public final class ot4 implements ru4 {
    public final byte a;
    public final Object b;

    public ot4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                st4 st4Var = (st4) obj2;
                e8f e8fVar = (e8f) obj;
                if (e8fVar == null) {
                    return null;
                }
                if ((st4Var.b & 2048) != 0 && zk2.f(e8fVar.g)) {
                    return null;
                }
                return e8fVar;
            case 1:
                q56 q56Var = (q56) obj2;
                Map.Entry entry = (Map.Entry) obj;
                q56Var.getClass();
                entry.getClass();
                return new xo6(entry, q56Var);
            case 2:
                jl7 jl7Var = (jl7) obj2;
                e8f e8fVar2 = (e8f) obj;
                if (e8fVar2 == null) {
                    return null;
                }
                if ((jl7Var.b & 1024) != 0 && zk2.f(e8fVar2.g)) {
                    return null;
                }
                return e8fVar2;
            case 3:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                sr5 sr5Var = (sr5) ((xc9) obj2).c;
                if (sr5Var.a(Math.max(height, width))) {
                    if (sr5Var.a(height)) {
                        height--;
                    }
                    if (sr5Var.a(width)) {
                        width--;
                    }
                    return rz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
                }
                return bitmap;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((pe) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return rz.r(bitmap2);
        }
    }
}
