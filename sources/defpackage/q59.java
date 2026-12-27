package defpackage;

import android.os.Handler;
public final class q59 implements fg6 {
    public static final q59 r = new q59();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final hg6 f = new hg6(this);
    public final vp8 h = new vp8(this, (byte) 24);
    public final qs8 n = new qs8(this, (byte) 2);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(vf6.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final hg6 m() {
        return this.f;
    }
}
