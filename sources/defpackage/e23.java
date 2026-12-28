package defpackage;

import android.os.Looper;
public final class e23 extends wx4 implements uw4 {
    public final byte a;

    public e23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                ((f23) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (ilb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((f23) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (ilb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((f23) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((k08) this.receiver).c();
                return j4fVar;
            default:
                ((k08) this.receiver).c();
                return j4fVar;
        }
    }
}
