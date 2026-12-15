package defpackage;

import android.os.Handler;
public final class ox8 implements aa6 {
    public static final ox8 r = new ox8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final ca6 f = new ca6(this);
    public final il8 h = new il8(this, (byte) 19);
    public final nx8 n = new nx8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(q96.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final ca6 m() {
        return this.f;
    }
}
