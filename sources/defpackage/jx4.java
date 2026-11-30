package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class jx4 extends qa9 {
    public final trb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public ex0 n;

    public jx4(trb trbVar) {
        this.c = trbVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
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
    public final void t(defpackage.ub9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx4.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View r76Var;
        Context context = viewGroup.getContext();
        trb trbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            r76Var = new nh5(context, trbVar);
                        } else {
                            r76Var = new View(context);
                        }
                    } else {
                        r76Var = new n8(context, trbVar);
                        r76Var.setPadding(0, 0, 0, hl.M(14.0f));
                    }
                } else {
                    r76Var = new epb(context, trbVar);
                }
            } else {
                r76Var = new emb(context, trbVar);
            }
        } else {
            r76Var = new r76(context, trbVar);
        }
        return uv6.h(r76Var, r76Var, -1, -2);
    }
}
