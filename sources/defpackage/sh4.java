package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sh4 implements RequestDelegate {
    public final byte a;
    public final hi4 b;

    public sh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hi4 hi4Var2 = hi4Var;
                        switch (b2) {
                            case 0:
                                hi4Var2.F = 0;
                                if (tL_error2 == null) {
                                    xu2.u(null, 2131750698, j41.b0(hi4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                hi4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                hi4Var.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hi4 hi4Var2 = hi4Var;
                        switch (b2) {
                            case 0:
                                hi4Var2.F = 0;
                                if (tL_error2 == null) {
                                    xu2.u(null, 2131750698, j41.b0(hi4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                hi4Var2.g0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
