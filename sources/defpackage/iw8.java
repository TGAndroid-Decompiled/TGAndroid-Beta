package defpackage;

import android.os.Handler;
public final class iw8 implements z86 {
    public static final iw8 r = new iw8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final b96 f = new b96(this);
    public final ok8 h = new ok8(this, (byte) 16);
    public final tf8 n = new tf8(this, (byte) 4);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(p86.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final b96 m() {
        return this.f;
    }
}
