package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class ou4 extends LruCache {
    public final byte a;

    public ou4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !pu4.f0.containsKey(str)) {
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
                return ((f05) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                sg8 sg8Var = (sg8) obj2;
                return Math.max(1, xg8.a(sg8Var.q) + xg8.a(sg8Var.o) + xg8.a(sg8Var.n) + xg8.a(sg8Var.m) + xg8.a(sg8Var.l) + xg8.a(sg8Var.k) + xg8.a(sg8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
