package defpackage;

import android.os.Handler;
public final class hv8 implements p76 {
    public static final hv8 r = new hv8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final r76 f = new r76(this);
    public final vj8 h = new vj8(this, (byte) 13);
    public final vp8 n = new vp8(this, (byte) 1);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(f76.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final r76 m() {
        return this.f;
    }
}
