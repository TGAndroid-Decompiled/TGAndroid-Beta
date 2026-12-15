package defpackage;

import android.os.Handler;
public final class lx8 implements x96 {
    public static final lx8 r = new lx8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final z96 f = new z96(this);
    public final gl8 h = new gl8(this, (byte) 18);
    public final kx8 n = new kx8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(n96.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final z96 m() {
        return this.f;
    }
}
