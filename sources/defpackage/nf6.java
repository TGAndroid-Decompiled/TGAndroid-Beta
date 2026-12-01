package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nf6 implements RequestDelegate {
    public final byte a;
    public final ag6 b;

    public nf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ag6 ag6Var2 = ag6Var;
                        switch (b2) {
                            case 0:
                                ag6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                    return;
                                } else {
                                    ag6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    ag6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ag6Var2.b.b(false);
                                    nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                    return;
                                } else {
                                    ag6Var2.finishFragment();
                                    return;
                                }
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
                        ag6 ag6Var2 = ag6Var;
                        switch (b2) {
                            case 0:
                                ag6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                    return;
                                } else {
                                    ag6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    ag6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ag6Var2.b.b(false);
                                    nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                    return;
                                } else {
                                    ag6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
