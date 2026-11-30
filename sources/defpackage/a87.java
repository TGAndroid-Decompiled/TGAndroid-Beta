package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a87 implements RequestDelegate {
    public final byte a;
    public final g87 b;

    public a87(g87 g87Var, byte b) {
        this.a = b;
        this.b = g87Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final g87 g87Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        g87 g87Var2 = g87Var;
                        switch (b2) {
                            case 0:
                                g87Var2.e0(tLObject2, tL_error2);
                                return;
                            case 1:
                                g87Var2.c0(tLObject2, tL_error2);
                                return;
                            default:
                                g87Var2.d0(tLObject2, tL_error2);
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
                        g87 g87Var2 = g87Var;
                        switch (b2) {
                            case 0:
                                g87Var2.e0(tLObject2, tL_error2);
                                return;
                            case 1:
                                g87Var2.c0(tLObject2, tL_error2);
                                return;
                            default:
                                g87Var2.d0(tLObject2, tL_error2);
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
                        g87 g87Var2 = g87Var;
                        switch (b2) {
                            case 0:
                                g87Var2.e0(tLObject2, tL_error2);
                                return;
                            case 1:
                                g87Var2.c0(tLObject2, tL_error2);
                                return;
                            default:
                                g87Var2.d0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
