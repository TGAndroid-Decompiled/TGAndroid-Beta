package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ch4 implements RequestDelegate {
    public final byte a;
    public final rh4 b;

    public ch4(rh4 rh4Var, byte b) {
        this.a = b;
        this.b = rh4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final rh4 rh4Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rh4 rh4Var2 = rh4Var;
                        switch (b2) {
                            case 0:
                                rh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    gu2.u(null, 2131750700, h41.b0(rh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                rh4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                rh4Var.getClass();
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rh4 rh4Var2 = rh4Var;
                        switch (b2) {
                            case 0:
                                rh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    gu2.u(null, 2131750700, h41.b0(rh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                rh4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
