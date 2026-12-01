package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tf4 implements RequestDelegate {
    public final byte a;
    public final ig4 b;

    public tf4(ig4 ig4Var, byte b) {
        this.a = b;
        this.b = ig4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ig4 ig4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ig4 ig4Var2 = ig4Var;
                        switch (b2) {
                            case 0:
                                ig4Var2.F = 0;
                                if (tL_error2 == null) {
                                    et2.u(null, 2131750699, p31.b0(ig4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ig4Var2.f0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ig4Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ig4 ig4Var2 = ig4Var;
                        switch (b2) {
                            case 0:
                                ig4Var2.F = 0;
                                if (tL_error2 == null) {
                                    et2.u(null, 2131750699, p31.b0(ig4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ig4Var2.f0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
