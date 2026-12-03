package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class og4 implements RequestDelegate {
    public final byte a;
    public final dh4 b;

    public og4(dh4 dh4Var, byte b) {
        this.a = b;
        this.b = dh4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dh4 dh4Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dh4 dh4Var2 = dh4Var;
                        switch (b2) {
                            case 0:
                                dh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zt2.v(null, 2131750699, c41.b0(dh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                dh4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                dh4Var.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dh4 dh4Var2 = dh4Var;
                        switch (b2) {
                            case 0:
                                dh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zt2.v(null, 2131750699, c41.b0(dh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                dh4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
