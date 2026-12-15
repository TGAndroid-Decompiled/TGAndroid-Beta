package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vh4 implements RequestDelegate {
    public final byte a;
    public final ki4 b;

    public vh4(ki4 ki4Var, byte b) {
        this.a = b;
        this.b = ki4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ki4 ki4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ki4 ki4Var2 = ki4Var;
                        switch (b2) {
                            case 0:
                                ki4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zu2.u(null, 2131750701, m41.b0(ki4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ki4Var2.h0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ki4Var.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ki4 ki4Var2 = ki4Var;
                        switch (b2) {
                            case 0:
                                ki4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zu2.u(null, 2131750701, m41.b0(ki4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ki4Var2.h0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
