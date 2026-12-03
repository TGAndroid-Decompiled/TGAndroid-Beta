package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class va7 implements RequestDelegate {
    public final byte a;
    public final bb7 b;

    public va7(bb7 bb7Var, byte b) {
        this.a = b;
        this.b = bb7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bb7 bb7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bb7 bb7Var2 = bb7Var;
                        switch (b2) {
                            case 0:
                                bb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                bb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                bb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bb7 bb7Var2 = bb7Var;
                        switch (b2) {
                            case 0:
                                bb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                bb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                bb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bb7 bb7Var2 = bb7Var;
                        switch (b2) {
                            case 0:
                                bb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                bb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                bb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
