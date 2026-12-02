package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mf6 implements RequestDelegate {
    public final byte a;
    public final zf6 b;

    public mf6(zf6 zf6Var, byte b) {
        this.a = b;
        this.b = zf6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zf6 zf6Var = this.b;
        switch (b) {
            case 0:
                zf6Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zf6 zf6Var2 = zf6Var;
                        switch (b2) {
                            case 0:
                                zf6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                    return;
                                } else {
                                    zf6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    zf6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    zf6Var2.b.b(false);
                                    psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                    return;
                                } else {
                                    zf6Var2.finishFragment();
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
                        zf6 zf6Var2 = zf6Var;
                        switch (b2) {
                            case 0:
                                zf6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                    return;
                                } else {
                                    zf6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    zf6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    zf6Var2.b.b(false);
                                    psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                    return;
                                } else {
                                    zf6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
