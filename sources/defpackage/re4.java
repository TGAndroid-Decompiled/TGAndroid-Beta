package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class re4 implements RequestDelegate {
    public final byte a;
    public final gf4 b;

    public re4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gf4 gf4Var2 = gf4Var;
                        switch (b2) {
                            case 0:
                                gf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ks2.v(null, 2131750699, e31.b0(gf4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                gf4Var2.e0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                gf4Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gf4 gf4Var2 = gf4Var;
                        switch (b2) {
                            case 0:
                                gf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ks2.v(null, 2131750699, e31.b0(gf4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                gf4Var2.e0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
