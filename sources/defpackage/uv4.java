package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class uv4 extends LruCache {
    public final byte a;

    public uv4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !vv4.f0.containsKey(str)) {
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
                return ((y15) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                ej8 ej8Var = (ej8) obj2;
                return Math.max(1, jj8.a(ej8Var.q) + jj8.a(ej8Var.o) + jj8.a(ej8Var.n) + jj8.a(ej8Var.m) + jj8.a(ej8Var.l) + jj8.a(ej8Var.k) + jj8.a(ej8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
