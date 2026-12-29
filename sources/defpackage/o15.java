package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class o15 extends bh9 {
    public final ule c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uy0 n;

    public o15(ule uleVar) {
        this.c = uleVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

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
    public final void t(defpackage.ci9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o15.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View lc6Var;
        Context context = viewGroup.getContext();
        ule uleVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            lc6Var = new am5(context, uleVar);
                        } else {
                            lc6Var = new View(context);
                        }
                    } else {
                        lc6Var = new n8(context, uleVar);
                        lc6Var.setPadding(0, 0, 0, nm.M(14.0f));
                    }
                } else {
                    lc6Var = new eje(context, uleVar);
                }
            } else {
                lc6Var = new lge(context, uleVar);
            }
        } else {
            lc6Var = new lc6(context, uleVar);
        }
        return zt6.i(lc6Var, lc6Var, -1, -2);
    }
}
