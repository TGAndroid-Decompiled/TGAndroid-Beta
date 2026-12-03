package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class mw4 extends LruCache {
    public final byte a;

    public mw4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !nw4.f0.containsKey(str)) {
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
                return ((r25) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                vj8 vj8Var = (vj8) obj2;
                return Math.max(1, ak8.a(vj8Var.q) + ak8.a(vj8Var.o) + ak8.a(vj8Var.n) + ak8.a(vj8Var.m) + ak8.a(vj8Var.l) + ak8.a(vj8Var.k) + ak8.a(vj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
