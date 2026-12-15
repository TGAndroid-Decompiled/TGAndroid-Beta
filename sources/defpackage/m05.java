package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class m05 extends fg9 {
    public final cyb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public m05(cyb cybVar) {
        this.c = cybVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override
    public final int b() {
        return 5;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 3;
            }
            if (i == 4) {
                return 4;
            }
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.hh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m05.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ec6Var;
        Context context = viewGroup.getContext();
        cyb cybVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ec6Var = new xl5(context, cybVar);
                        } else {
                            ec6Var = new View(context);
                        }
                    } else {
                        ec6Var = new p8(context, cybVar);
                        ec6Var.setPadding(0, 0, 0, bm.M(14.0f));
                    }
                } else {
                    ec6Var = new pvb(context, cybVar);
                }
            } else {
                ec6Var = new qsb(context, cybVar);
            }
        } else {
            ec6Var = new ec6(context, cybVar);
        }
        return g37.h(ec6Var, ec6Var, -1, -2);
    }
}
