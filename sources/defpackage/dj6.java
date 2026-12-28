package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dj6 implements RequestDelegate {
    public final byte a;
    public final pj6 b;

    public dj6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                pj6Var.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        hqb hqbVar = hqb.boolFalse;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pj6 pj6Var2 = pj6Var;
                        switch (b2) {
                            case 0:
                                pj6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    u41.e0(tL_error2);
                                    return;
                                } else if (emb.d(hqbVar, tLObject2)) {
                                    emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                    return;
                                } else {
                                    pj6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    pj6Var2.b.b(false);
                                    u41.e0(tL_error2);
                                    return;
                                } else if (emb.d(hqbVar, tLObject2)) {
                                    pj6Var2.b.b(false);
                                    emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                    return;
                                } else {
                                    pj6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        hqb hqbVar = hqb.boolFalse;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pj6 pj6Var2 = pj6Var;
                        switch (b2) {
                            case 0:
                                pj6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    u41.e0(tL_error2);
                                    return;
                                } else if (emb.d(hqbVar, tLObject2)) {
                                    emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                    return;
                                } else {
                                    pj6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    pj6Var2.b.b(false);
                                    u41.e0(tL_error2);
                                    return;
                                } else if (emb.d(hqbVar, tLObject2)) {
                                    pj6Var2.b.b(false);
                                    emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                    return;
                                } else {
                                    pj6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
