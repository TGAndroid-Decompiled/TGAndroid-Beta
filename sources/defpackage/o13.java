package defpackage;

import android.os.Looper;
public final class o13 extends wt4 implements us4 {
    public final byte a;

    public o13(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                ((p13) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (egb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((p13) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (egb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((p13) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((au7) this.receiver).c();
                return iccVar;
            default:
                ((au7) this.receiver).c();
                return iccVar;
        }
    }
}
