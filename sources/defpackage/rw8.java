package defpackage;

import android.os.Handler;
public final class rw8 implements b96 {
    public static final rw8 r = new rw8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final d96 f = new d96(this);
    public final mk8 h = new mk8(this, (byte) 18);
    public final wl8 n = new wl8(this, (byte) 1);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(r86.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final d96 m() {
        return this.f;
    }
}
