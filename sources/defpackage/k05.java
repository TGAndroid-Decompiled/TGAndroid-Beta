package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class k05 extends dg9 {
    public final ayb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public k05(ayb aybVar) {
        this.c = aybVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
    public final void t(defpackage.fh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k05.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View cc6Var;
        Context context = viewGroup.getContext();
        ayb aybVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            cc6Var = new vl5(context, aybVar);
                        } else {
                            cc6Var = new View(context);
                        }
                    } else {
                        cc6Var = new p8(context, aybVar);
                        cc6Var.setPadding(0, 0, 0, bm.M(14.0f));
                    }
                } else {
                    cc6Var = new nvb(context, aybVar);
                }
            } else {
                cc6Var = new nsb(context, aybVar);
            }
        } else {
            cc6Var = new cc6(context, aybVar);
        }
        return e37.h(cc6Var, cc6Var, -1, -2);
    }
}
