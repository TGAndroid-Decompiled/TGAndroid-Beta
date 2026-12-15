package defpackage;

import android.os.Handler;
public final class mx8 implements y96 {
    public static final mx8 r = new mx8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final aa6 f = new aa6(this);
    public final hl8 h = new hl8(this, (byte) 18);
    public final lx8 n = new lx8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(o96.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final aa6 m() {
        return this.f;
    }
}
