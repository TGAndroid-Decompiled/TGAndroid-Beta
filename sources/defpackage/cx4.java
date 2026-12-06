package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;
public final class cx4 extends LruCache {
    public final byte a;

    public cx4(int i, byte b) {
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
                if (!bitmap.isRecycled() && !dx4.f0.containsKey(str)) {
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
                return ((h35) obj2).d;
            case 2:
                Long l2 = (Long) obj;
                kl8 kl8Var = (kl8) obj2;
                return Math.max(1, pl8.a(kl8Var.q) + pl8.a(kl8Var.o) + pl8.a(kl8Var.n) + pl8.a(kl8Var.m) + pl8.a(kl8Var.l) + pl8.a(kl8Var.k) + pl8.a(kl8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
