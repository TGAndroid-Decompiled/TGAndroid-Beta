package defpackage;

import android.os.Handler;
public final class dz8 implements ma6 {
    public static final dz8 r = new dz8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final oa6 f = new oa6(this);
    public final zm8 h = new zm8(this, (byte) 17);
    public final pr4 n = new pr4(this, (byte) 28);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(ca6.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final oa6 m() {
        return this.f;
    }
}
