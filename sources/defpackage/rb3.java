package defpackage;

import android.os.Handler;
public final class rb3 implements ot3 {
    public final mt3 a;
    public jt3 b;
    public boolean c;
    public final sb3 d;

    public rb3(sb3 sb3Var, mt3 mt3Var) {
        this.d = sb3Var;
        this.a = mt3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        pjf.c0(handler, new qb3(this, (byte) 0));
    }
}
