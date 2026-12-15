package defpackage;

import android.os.Handler;
public final class rd3 implements lu3 {
    public final ju3 a;
    public gu3 b;
    public boolean c;
    public final sd3 d;

    public rd3(sd3 sd3Var, ju3 ju3Var) {
        this.d = sd3Var;
        this.a = ju3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        gmc.X(handler, new pe2(this, (byte) 28));
    }
}
