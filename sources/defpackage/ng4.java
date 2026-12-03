package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ng4 implements RequestDelegate {
    public final byte a;
    public final ch4 b;

    public ng4(ch4 ch4Var, byte b) {
        this.a = b;
        this.b = ch4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ch4 ch4Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ch4 ch4Var2 = ch4Var;
                        switch (b2) {
                            case 0:
                                ch4Var2.F = 0;
                                if (tL_error2 == null) {
                                    wt2.v(null, 2131750699, b41.b0(ch4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ch4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ch4Var.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ch4 ch4Var2 = ch4Var;
                        switch (b2) {
                            case 0:
                                ch4Var2.F = 0;
                                if (tL_error2 == null) {
                                    wt2.v(null, 2131750699, b41.b0(ch4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ch4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
