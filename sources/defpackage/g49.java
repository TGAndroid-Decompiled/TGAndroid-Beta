package defpackage;

import android.os.Handler;
public final class g49 implements ef6 {
    public static final g49 r = new g49();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final gf6 f = new gf6(this);
    public final pr8 h = new pr8(this, (byte) 19);
    public final kf8 n = new kf8(this, (byte) 7);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(ue6.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final gf6 m() {
        return this.f;
    }
}
