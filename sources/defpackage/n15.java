package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class n15 extends jf9 {
    public final wie c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uy0 n;

    public n15(wie wieVar) {
        this.c = wieVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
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
    public final void t(defpackage.kg9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n15.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View hc6Var;
        Context context = viewGroup.getContext();
        wie wieVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            hc6Var = new yl5(context, wieVar);
                        } else {
                            hc6Var = new View(context);
                        }
                    } else {
                        hc6Var = new n8(context, wieVar);
                        hc6Var.setPadding(0, 0, 0, nm.M(14.0f));
                    }
                } else {
                    hc6Var = new ige(context, wieVar);
                }
            } else {
                hc6Var = new pde(context, wieVar);
            }
        } else {
            hc6Var = new hc6(context, wieVar);
        }
        return ss6.i(hc6Var, hc6Var, -1, -2);
    }
}
