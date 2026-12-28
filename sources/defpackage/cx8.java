package defpackage;

import android.os.Handler;
public final class cx8 implements da6 {
    public static final cx8 r = new cx8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final fa6 f = new fa6(this);
    public final hh8 h = new hh8(this, (byte) 27);
    public final mk4 n = new mk4(this);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(t96.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final fa6 m() {
        return this.f;
    }
}
