package defpackage;

import android.os.Handler;
public final class gd3 implements ev3 {
    public final cv3 a;
    public zu3 b;
    public boolean c;
    public final hd3 d;

    public gd3(hd3 hd3Var, cv3 cv3Var) {
        this.d = hd3Var;
        this.a = cv3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        lbf.c0(handler, new fd3(this, (byte) 0));
    }
}
