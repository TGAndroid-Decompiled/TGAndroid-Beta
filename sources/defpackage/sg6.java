package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sg6 implements RequestDelegate {
    public final byte a;
    public final fh6 b;

    public sg6(fh6 fh6Var, byte b) {
        this.a = b;
        this.b = fh6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fh6 fh6Var = this.b;
        switch (b) {
            case 0:
                fh6Var.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fh6 fh6Var2 = fh6Var;
                        switch (b2) {
                            case 0:
                                fh6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                    return;
                                } else {
                                    fh6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    fh6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    fh6Var2.b.b(false);
                                    wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                    return;
                                } else {
                                    fh6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fh6 fh6Var2 = fh6Var;
                        switch (b2) {
                            case 0:
                                fh6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                    return;
                                } else {
                                    fh6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    fh6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    fh6Var2.b.b(false);
                                    wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                    return;
                                } else {
                                    fh6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
