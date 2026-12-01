package defpackage;

import android.os.Handler;
public final class it8 implements l66 {
    public static final it8 r = new it8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final n66 f = new n66(this);
    public final dl8 h = new dl8(this, (byte) 7);
    public final mi4 n = new mi4(this, (byte) 25);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(b66.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final n66 m() {
        return this.f;
    }
}
