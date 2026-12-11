package defpackage;

import android.os.Looper;
public final class n23 extends dw4 implements bv4 {
    public final byte a;

    public n23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                ((o23) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (mlb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((o23) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (mlb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((o23) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((bz7) this.receiver).c();
                return mhcVar;
            default:
                ((bz7) this.receiver).c();
                return mhcVar;
        }
    }
}
