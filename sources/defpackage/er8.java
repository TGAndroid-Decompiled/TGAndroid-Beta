package defpackage;

import android.os.Handler;
public final class er8 implements f56 {
    public static final er8 r = new er8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final h56 f = new h56(this);
    public final aj8 h = new aj8(this, (byte) 6);
    public final dr8 n = new dr8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(v46.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final h56 m() {
        return this.f;
    }
}
