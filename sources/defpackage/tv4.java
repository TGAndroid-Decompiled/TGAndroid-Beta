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
                gj8 gj8Var = (gj8) obj2;
                return Math.max(1, lj8.a(gj8Var.q) + lj8.a(gj8Var.o) + lj8.a(gj8Var.n) + lj8.a(gj8Var.m) + lj8.a(gj8Var.l) + lj8.a(gj8Var.k) + lj8.a(gj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
