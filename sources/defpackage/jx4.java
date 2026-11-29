package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class jx4 extends t99 {
    public final wqb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public dy0 n;

    public jx4(wqb wqbVar) {
        this.c = wqbVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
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
    public final void t(defpackage.xa9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx4.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View i76Var;
        Context context = viewGroup.getContext();
        wqb wqbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            i76Var = new eh5(context, wqbVar);
                        } else {
                            i76Var = new View(context);
                        }
                    } else {
                        i76Var = new n8(context, wqbVar);
                        i76Var.setPadding(0, 0, 0, hm.L(14.0f));
                    }
                } else {
                    i76Var = new iob(context, wqbVar);
                }
            } else {
                i76Var = new hlb(context, wqbVar);
            }
        } else {
            i76Var = new i76(context, wqbVar);
        }
        return ow6.h(i76Var, i76Var, -1, -2);
    }
}
