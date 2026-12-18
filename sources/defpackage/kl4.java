package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kl4 implements RequestDelegate {
    public final byte a;
    public final zl4 b;

    public kl4(zl4 zl4Var, byte b) {
        this.a = b;
        this.b = zl4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zl4 zl4Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zl4 zl4Var2 = zl4Var;
                        switch (b2) {
                            case 0:
                                zl4Var2.I = 0;
                                if (tL_error2 == null) {
                                    xv2.v(null, 2131750701, d51.b0(zl4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                zl4Var2.n0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                zl4Var.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zl4 zl4Var2 = zl4Var;
                        switch (b2) {
                            case 0:
                                zl4Var2.I = 0;
                                if (tL_error2 == null) {
                                    xv2.v(null, 2131750701, d51.b0(zl4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                zl4Var2.n0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
