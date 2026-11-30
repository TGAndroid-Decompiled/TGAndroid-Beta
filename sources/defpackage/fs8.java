package defpackage;

import android.os.Handler;
public final class fs8 implements n56 {
    public static final fs8 r = new fs8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final p56 f = new p56(this);
    public final hk8 h = new hk8(this, (byte) 5);
    public final es8 n = new es8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(d56.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final p56 m() {
        return this.f;
    }
}
