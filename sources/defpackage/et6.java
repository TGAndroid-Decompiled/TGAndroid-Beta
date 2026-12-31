package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class et6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final jh0 d;

    public et6(jh0 jh0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = jh0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        jh0 jh0Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new q71((cw6) jh0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                pm.h3(new q71((gg7) jh0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
