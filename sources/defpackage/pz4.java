package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class pz4 extends be9 {
    public final nvb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public hy0 n;

    public pz4(nvb nvbVar) {
        this.c = nvbVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(defpackage.ef9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz4.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View y96Var;
        Context context = viewGroup.getContext();
        nvb nvbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            y96Var = new uj5(context, nvbVar);
                        } else {
                            y96Var = new View(context);
                        }
                    } else {
                        y96Var = new p8(context, nvbVar);
                        y96Var.setPadding(0, 0, 0, ul.M(14.0f));
                    }
                } else {
                    y96Var = new zsb(context, nvbVar);
                }
            } else {
                y96Var = new zpb(context, nvbVar);
            }
        } else {
            y96Var = new y96(context, nvbVar);
        }
        return ez6.h(y96Var, y96Var, -1, -2);
    }
}
