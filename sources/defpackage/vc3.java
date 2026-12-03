package defpackage;

import android.os.Handler;
public final class vc3 implements qt3 {
    public final ot3 a;
    public lt3 b;
    public boolean c;
    public final wc3 d;

    public vc3(wc3 wc3Var, ot3 ot3Var) {
        this.d = wc3Var;
        this.a = ot3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        hic.X(handler, new ce2(this, (byte) 28));
    }
}
