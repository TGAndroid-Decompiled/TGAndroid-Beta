package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tj7 implements RequestDelegate {
    public final byte a;
    public final bk7 b;

    public tj7(bk7 bk7Var, byte b) {
        this.a = b;
        this.b = bk7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bk7 bk7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk7 bk7Var2 = bk7Var;
                        switch (b2) {
                            case 0:
                                bk7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                bk7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                bk7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk7 bk7Var2 = bk7Var;
                        switch (b2) {
                            case 0:
                                bk7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                bk7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                bk7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk7 bk7Var2 = bk7Var;
                        switch (b2) {
                            case 0:
                                bk7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                bk7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                bk7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
