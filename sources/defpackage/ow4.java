package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class ow4 extends LruCache {
    public final byte a;

    public ow4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !pw4.f0.containsKey(str)) {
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
                return ((t25) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                wj8 wj8Var = (wj8) obj2;
                return Math.max(1, bk8.a(wj8Var.q) + bk8.a(wj8Var.o) + bk8.a(wj8Var.n) + bk8.a(wj8Var.m) + bk8.a(wj8Var.l) + bk8.a(wj8Var.k) + bk8.a(wj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
