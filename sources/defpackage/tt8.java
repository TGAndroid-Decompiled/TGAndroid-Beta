package defpackage;

import android.os.Handler;
public final class tt8 implements w66 {
    public static final tt8 r = new tt8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final y66 f = new y66(this);
    public final ke8 h = new ke8(this, (byte) 26);
    public final ej4 n = new ej4(this, (byte) 26);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(m66.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final y66 m() {
        return this.f;
    }
}
