package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class kg6 implements RequestDelegate {
    public final byte a;
    public final ug6 b;

    public kg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        flb flbVar = flb.boolFalse;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        ug6 ug6Var2 = ug6Var;
                        switch (b2) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (jxbVar2 != null) {
                                    j41.c0(jxbVar2);
                                    return;
                                } else if (loa.d(flbVar, tLObject2)) {
                                    loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (jxbVar2 != null) {
                                    ug6Var2.b.b(false);
                                    j41.c0(jxbVar2);
                                    return;
                                } else if (loa.d(flbVar, tLObject2)) {
                                    ug6Var2.b.b(false);
                                    loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        flb flbVar = flb.boolFalse;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        ug6 ug6Var2 = ug6Var;
                        switch (b2) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (jxbVar2 != null) {
                                    j41.c0(jxbVar2);
                                    return;
                                } else if (loa.d(flbVar, tLObject2)) {
                                    loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (jxbVar2 != null) {
                                    ug6Var2.b.b(false);
                                    j41.c0(jxbVar2);
                                    return;
                                } else if (loa.d(flbVar, tLObject2)) {
                                    ug6Var2.b.b(false);
                                    loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
