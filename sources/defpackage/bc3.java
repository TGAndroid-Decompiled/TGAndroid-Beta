package defpackage;

import android.os.Handler;
public final class bc3 implements ws3 {
    public final us3 a;
    public rs3 b;
    public boolean c;
    public final cc3 d;

    public bc3(cc3 cc3Var, us3 us3Var) {
        this.d = cc3Var;
        this.a = us3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        jhc.X(handler, new od2(this, (byte) 28));
    }
}
