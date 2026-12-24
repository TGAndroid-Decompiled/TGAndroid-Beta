package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class om4 implements RequestDelegate {
    public final byte a;
    public final dn4 b;

    public om4(dn4 dn4Var, byte b) {
        this.a = b;
        this.b = dn4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dn4 dn4Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dn4 dn4Var2 = dn4Var;
                        switch (b2) {
                            case 0:
                                dn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    ax2.v(null, 2131750665, d61.b0(dn4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                dn4Var2.n0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                dn4Var.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dn4 dn4Var2 = dn4Var;
                        switch (b2) {
                            case 0:
                                dn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    ax2.v(null, 2131750665, d61.b0(dn4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                dn4Var2.n0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
