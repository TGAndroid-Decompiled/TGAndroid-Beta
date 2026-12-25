package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class b35 extends LruCache {
    public final byte a;

    public b35(int i, byte b) {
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
                if (!bitmap.isRecycled() && !c35.i0.containsKey(str)) {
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
                return ((wa5) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                pu8 pu8Var = (pu8) obj2;
                return Math.max(1, uu8.a(pu8Var.q) + uu8.a(pu8Var.o) + uu8.a(pu8Var.n) + uu8.a(pu8Var.m) + uu8.a(pu8Var.l) + uu8.a(pu8Var.k) + uu8.a(pu8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
