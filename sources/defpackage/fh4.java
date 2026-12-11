package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fh4 implements RequestDelegate {
    public final byte a;
    public final uh4 b;

    public fh4(uh4 uh4Var, byte b) {
        this.a = b;
        this.b = uh4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uh4 uh4Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uh4 uh4Var2 = uh4Var;
                        switch (b2) {
                            case 0:
                                uh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ku2.u(null, 2131750701, m41.b0(uh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                uh4Var2.h0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                uh4Var.getClass();
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uh4 uh4Var2 = uh4Var;
                        switch (b2) {
                            case 0:
                                uh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ku2.u(null, 2131750701, m41.b0(uh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                uh4Var2.h0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
