package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class tx4 extends LruCache {
    public final byte a;

    public tx4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !ux4.f0.containsKey(str)) {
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
                return ((x45) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                hn8 hn8Var = (hn8) obj2;
                return Math.max(1, mn8.a(hn8Var.q) + mn8.a(hn8Var.o) + mn8.a(hn8Var.n) + mn8.a(hn8Var.m) + mn8.a(hn8Var.l) + mn8.a(hn8Var.k) + mn8.a(hn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
