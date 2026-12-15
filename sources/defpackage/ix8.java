package defpackage;

import android.os.Handler;
public final class ix8 implements v96 {
    public static final ix8 r = new ix8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final x96 f = new x96(this);
    public final dl8 h = new dl8(this, (byte) 18);
    public final hx8 n = new hx8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(l96.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final x96 m() {
        return this.f;
    }
}
