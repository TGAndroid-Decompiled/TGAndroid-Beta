package defpackage;

import android.os.Looper;
public final class k23 extends aw4 implements yu4 {
    public final byte a;

    public k23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                ((l23) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (vkb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((l23) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (vkb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((l23) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((jy7) this.receiver).c();
                return chcVar;
            default:
                ((jy7) this.receiver).c();
                return chcVar;
        }
    }
}
