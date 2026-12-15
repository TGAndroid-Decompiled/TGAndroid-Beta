package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class j05 extends cg9 {
    public final yxb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public j05(yxb yxbVar) {
        this.c = yxbVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
    public final void t(defpackage.eh9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j05.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View bc6Var;
        Context context = viewGroup.getContext();
        yxb yxbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            bc6Var = new ul5(context, yxbVar);
                        } else {
                            bc6Var = new View(context);
                        }
                    } else {
                        bc6Var = new p8(context, yxbVar);
                        bc6Var.setPadding(0, 0, 0, bm.M(14.0f));
                    }
                } else {
                    bc6Var = new lvb(context, yxbVar);
                }
            } else {
                bc6Var = new ksb(context, yxbVar);
            }
        } else {
            bc6Var = new bc6(context, yxbVar);
        }
        return d37.h(bc6Var, bc6Var, -1, -2);
    }
}
