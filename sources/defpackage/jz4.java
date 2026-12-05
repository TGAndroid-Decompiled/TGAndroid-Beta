package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class jz4 extends sd9 {
    public final hvb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public cy0 n;

    public jz4(hvb hvbVar) {
        this.c = hvbVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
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
    public final void t(defpackage.ue9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz4.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View t96Var;
        Context context = viewGroup.getContext();
        hvb hvbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            t96Var = new oj5(context, hvbVar);
                        } else {
                            t96Var = new View(context);
                        }
                    } else {
                        t96Var = new o8(context, hvbVar);
                        t96Var.setPadding(0, 0, 0, pl.M(14.0f));
                    }
                } else {
                    t96Var = new ssb(context, hvbVar);
                }
            } else {
                t96Var = new rpb(context, hvbVar);
            }
        } else {
            t96Var = new t96(context, hvbVar);
        }
        return wx6.h(t96Var, t96Var, -1, -2);
    }
}
