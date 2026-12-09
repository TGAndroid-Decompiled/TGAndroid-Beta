package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class tz4 extends gf9 {
    public final iwb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public tz4(iwb iwbVar) {
        this.c = iwbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(defpackage.ig9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz4.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View eb6Var;
        Context context = viewGroup.getContext();
        iwb iwbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            eb6Var = new yk5(context, iwbVar);
                        } else {
                            eb6Var = new View(context);
                        }
                    } else {
                        eb6Var = new p8(context, iwbVar);
                        eb6Var.setPadding(0, 0, 0, bm.M(14.0f));
                    }
                } else {
                    eb6Var = new vtb(context, iwbVar);
                }
            } else {
                eb6Var = new vqb(context, iwbVar);
            }
        } else {
            eb6Var = new eb6(context, iwbVar);
        }
        return j07.h(eb6Var, eb6Var, -1, -2);
    }
}
