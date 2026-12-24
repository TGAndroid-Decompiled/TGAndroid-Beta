package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ik7 implements RequestDelegate {
    public final byte a;
    public final qk7 b;

    public ik7(qk7 qk7Var, byte b) {
        this.a = b;
        this.b = qk7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qk7 qk7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qk7 qk7Var2 = qk7Var;
                        switch (b2) {
                            case 0:
                                qk7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                qk7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                qk7Var2.m0(tLObject2, tL_error2);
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
                        qk7 qk7Var2 = qk7Var;
                        switch (b2) {
                            case 0:
                                qk7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                qk7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                qk7Var2.m0(tLObject2, tL_error2);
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
                        qk7 qk7Var2 = qk7Var;
                        switch (b2) {
                            case 0:
                                qk7Var2.n0(tLObject2, tL_error2);
                                return;
                            case 1:
                                qk7Var2.l0(tLObject2, tL_error2);
                                return;
                            default:
                                qk7Var2.m0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
