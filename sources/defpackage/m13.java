package defpackage;

import android.os.Looper;
public final class m13 extends tu4 implements rt4 {
    public final byte a;

    public m13(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                ((n13) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (gib.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((n13) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (gib.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((n13) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((cw7) this.receiver).c();
                return jecVar;
            default:
                ((cw7) this.receiver).c();
                return jecVar;
        }
    }
}
