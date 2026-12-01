package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class fy4 extends pb9 {
    public final vsb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public px0 n;

    public fy4(vsb vsbVar) {
        this.c = vsbVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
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
    public final void t(defpackage.vc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy4.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View n86Var;
        Context context = viewGroup.getContext();
        vsb vsbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            n86Var = new ki5(context, vsbVar);
                        } else {
                            n86Var = new View(context);
                        }
                    } else {
                        n86Var = new n8(context, vsbVar);
                        n86Var.setPadding(0, 0, 0, gl.M(14.0f));
                    }
                } else {
                    n86Var = new hqb(context, vsbVar);
                }
            } else {
                n86Var = new hnb(context, vsbVar);
            }
        } else {
            n86Var = new n86(context, vsbVar);
        }
        return rw6.h(n86Var, n86Var, -1, -2);
    }
}
