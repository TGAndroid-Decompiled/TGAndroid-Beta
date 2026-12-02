package defpackage;

import android.os.Looper;
public final class f23 extends mv4 implements ku4 {
    public final byte a;

    public f23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                ((g23) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (ajb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((g23) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (ajb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((g23) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((tw7) this.receiver).c();
                return gfcVar;
            default:
                ((tw7) this.receiver).c();
                return gfcVar;
        }
    }
}
