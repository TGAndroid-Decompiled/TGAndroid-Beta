package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ca7 implements RequestDelegate {
    public final byte a;
    public final ia7 b;

    public ca7(ia7 ia7Var, byte b) {
        this.a = b;
        this.b = ia7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ia7 ia7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ia7 ia7Var2 = ia7Var;
                        switch (b2) {
                            case 0:
                                ia7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ia7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                ia7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ia7 ia7Var2 = ia7Var;
                        switch (b2) {
                            case 0:
                                ia7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ia7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                ia7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ia7 ia7Var2 = ia7Var;
                        switch (b2) {
                            case 0:
                                ia7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ia7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                ia7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
