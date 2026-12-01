package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class tv4 extends LruCache {
    public final byte a;

    public tv4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !uv4.f0.containsKey(str)) {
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
                return ((x15) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                cj8 cj8Var = (cj8) obj2;
                return Math.max(1, hj8.a(cj8Var.q) + hj8.a(cj8Var.o) + hj8.a(cj8Var.n) + hj8.a(cj8Var.m) + hj8.a(cj8Var.l) + hj8.a(cj8Var.k) + hj8.a(cj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
