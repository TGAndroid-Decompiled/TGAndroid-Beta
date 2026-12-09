package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gh4 implements RequestDelegate {
    public final byte a;
    public final vh4 b;

    public gh4(vh4 vh4Var, byte b) {
        this.a = b;
        this.b = vh4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vh4 vh4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh4 vh4Var2 = vh4Var;
                        switch (b2) {
                            case 0:
                                vh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    lu2.u(null, 2131750700, m41.b0(vh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                vh4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                vh4Var.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh4 vh4Var2 = vh4Var;
                        switch (b2) {
                            case 0:
                                vh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    lu2.u(null, 2131750700, m41.b0(vh4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                vh4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
