package defpackage;

import android.os.Handler;
public final class v59 implements ng6 {
    public static final v59 r = new v59();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final pg6 f = new pg6(this);
    public final aq8 h = new aq8(this, (byte) 24);
    public final zp8 n = new zp8(this, (byte) 5);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(dg6.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final pg6 m() {
        return this.f;
    }
}
