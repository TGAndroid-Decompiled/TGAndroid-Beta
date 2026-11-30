package defpackage;

import android.os.Looper;
public final class s03 extends rt4 implements ps4 {
    public final byte a;

    public s03(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                ((t03) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (ufb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((t03) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (ufb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((t03) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((qt7) this.receiver).c();
                return xbcVar;
            default:
                ((qt7) this.receiver).c();
                return xbcVar;
        }
    }
}
