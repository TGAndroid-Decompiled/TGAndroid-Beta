package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class cy4 extends LruCache {
    public final byte a;

    public cy4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !dy4.f0.containsKey(str)) {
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
                return ((l55) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                Long l3 = (Long) obj;
                dp8 dp8Var = (dp8) obj2;
                return Math.max(1, ip8.a(dp8Var.q) + ip8.a(dp8Var.o) + ip8.a(dp8Var.n) + ip8.a(dp8Var.m) + ip8.a(dp8Var.l) + ip8.a(dp8Var.k) + ip8.a(dp8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
