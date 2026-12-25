package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mm4 implements RequestDelegate {
    public final byte a;
    public final bn4 b;

    public mm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bn4 bn4Var2 = bn4Var;
                        switch (b2) {
                            case 0:
                                bn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    yw2.v(null, 2131750665, b61.b0(bn4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                bn4Var2.n0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                bn4Var.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bn4 bn4Var2 = bn4Var;
                        switch (b2) {
                            case 0:
                                bn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    yw2.v(null, 2131750665, b61.b0(bn4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                bn4Var2.n0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
