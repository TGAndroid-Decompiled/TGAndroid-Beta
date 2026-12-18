package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ho6 implements RequestDelegate {
    public final byte a;
    public final uo6 b;

    public ho6(uo6 uo6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                uo6Var.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uo6 uo6Var2 = uo6Var;
                        switch (b2) {
                            case 0:
                                uo6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    d51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    cyb.v(null, 2131743401, d51.b0(uo6Var2), null);
                                    return;
                                } else {
                                    uo6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    uo6Var2.b.b(false);
                                    d51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    uo6Var2.b.b(false);
                                    cyb.v(null, 2131743401, d51.b0(uo6Var2), null);
                                    return;
                                } else {
                                    uo6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uo6 uo6Var2 = uo6Var;
                        switch (b2) {
                            case 0:
                                uo6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    d51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    cyb.v(null, 2131743401, d51.b0(uo6Var2), null);
                                    return;
                                } else {
                                    uo6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    uo6Var2.b.b(false);
                                    d51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    uo6Var2.b.b(false);
                                    cyb.v(null, 2131743401, d51.b0(uo6Var2), null);
                                    return;
                                } else {
                                    uo6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
