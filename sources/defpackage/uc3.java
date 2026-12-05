package defpackage;

import android.os.Handler;
public final class uc3 implements rt3 {
    public final pt3 a;
    public mt3 b;
    public boolean c;
    public final vc3 d;

    public uc3(vc3 vc3Var, pt3 pt3Var) {
        this.d = vc3Var;
        this.a = pt3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        wjc.X(handler, new be2(this, (byte) 28));
    }
}
