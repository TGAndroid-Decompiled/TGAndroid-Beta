package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class d35 extends LruCache {
    public final byte a;

    public d35(int i, byte b) {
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
                if (!bitmap.isRecycled() && !e35.i0.containsKey(str)) {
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
                return ((ya5) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                Long l3 = (Long) obj;
                pv8 pv8Var = (pv8) obj2;
                return Math.max(1, uv8.a(pv8Var.q) + uv8.a(pv8Var.o) + uv8.a(pv8Var.n) + uv8.a(pv8Var.m) + uv8.a(pv8Var.l) + uv8.a(pv8Var.k) + uv8.a(pv8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
