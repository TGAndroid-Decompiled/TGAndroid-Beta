package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ig6 implements RequestDelegate {
    public final byte a;
    public final vg6 b;

    public ig6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vg6 vg6Var2 = vg6Var;
                        switch (b2) {
                            case 0:
                                vg6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    zzb.x(null, 2131743517, c41.b0(vg6Var2), null);
                                    return;
                                } else {
                                    vg6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    vg6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    vg6Var2.b.b(false);
                                    zzb.x(null, 2131743517, c41.b0(vg6Var2), null);
                                    return;
                                } else {
                                    vg6Var2.finishFragment();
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
                        vg6 vg6Var2 = vg6Var;
                        switch (b2) {
                            case 0:
                                vg6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    zzb.x(null, 2131743517, c41.b0(vg6Var2), null);
                                    return;
                                } else {
                                    vg6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    vg6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    vg6Var2.b.b(false);
                                    zzb.x(null, 2131743517, c41.b0(vg6Var2), null);
                                    return;
                                } else {
                                    vg6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
