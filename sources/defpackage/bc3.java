package defpackage;

import android.os.Handler;
public final class bc3 implements vs3 {
    public final ts3 a;
    public qs3 b;
    public boolean c;
    public final cc3 d;

    public bc3(cc3 cc3Var, ts3 ts3Var) {
        this.d = cc3Var;
        this.a = ts3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        ghc.X(handler, new od2(this, (byte) 28));
    }
}
