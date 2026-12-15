package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class h05 extends zf9 {
    public final rxb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public h05(rxb rxbVar) {
        this.c = rxbVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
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
    public final void t(defpackage.bh9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h05.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View zb6Var;
        Context context = viewGroup.getContext();
        rxb rxbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            zb6Var = new sl5(context, rxbVar);
                        } else {
                            zb6Var = new View(context);
                        }
                    } else {
                        zb6Var = new p8(context, rxbVar);
                        zb6Var.setPadding(0, 0, 0, bm.M(14.0f));
                    }
                } else {
                    zb6Var = new evb(context, rxbVar);
                }
            } else {
                zb6Var = new dsb(context, rxbVar);
            }
        } else {
            zb6Var = new zb6(context, rxbVar);
        }
        return a37.h(zb6Var, zb6Var, -1, -2);
    }
}
