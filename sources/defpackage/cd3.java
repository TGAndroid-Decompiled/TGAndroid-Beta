package defpackage;

import android.os.Handler;
public final class cd3 implements xt3 {
    public final vt3 a;
    public st3 b;
    public boolean c;
    public final ed3 d;

    public cd3(ed3 ed3Var, vt3 vt3Var) {
        this.d = ed3Var;
        this.a = vt3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        nkc.X(handler, new je2(this, (byte) 28));
    }
}
