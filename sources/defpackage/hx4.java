package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class hx4 extends LruCache {
    public final byte a;

    public hx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                Bitmap bitmap2 = (Bitmap) obj3;
                if (!bitmap.isRecycled() && !ix4.f0.containsKey(str)) {
                    bitmap.recycle();
                    return;
                }
                return;
            default:
                super.entryRemoved(z, obj, obj2, obj3);
                return;
        }
    }

    @Override
    public final int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                Long l = (Long) obj;
                return ((m45) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                rm8 rm8Var = (rm8) obj2;
                return Math.max(1, wm8.a(rm8Var.q) + wm8.a(rm8Var.o) + wm8.a(rm8Var.n) + wm8.a(rm8Var.m) + wm8.a(rm8Var.l) + wm8.a(rm8Var.k) + wm8.a(rm8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
