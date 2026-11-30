package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r69 extends k99 {
    public final Context c;
    public final v69 d;

    public r69(v69 v69Var, Context context) {
        this.d = v69Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        v69 v69Var = this.d;
        int i2 = v69Var.f;
        if (v69Var.e < 0) {
            i = v69Var.getMediaDataController().h.size();
        } else {
            i = 0;
        }
        return i2 + i + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        v69 v69Var = this.d;
        if (i == v69Var.c) {
            return 2;
        }
        if (i == v69Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        v69 v69Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) v69Var.getMediaDataController().h.get(i - v69Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) v69Var).currentAccount;
        boolean contains = str.contains(ot6.d0(i2).S());
        i3 = ((e) v69Var).currentAccount;
        ((xa0) na9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        vl5 vl5Var;
        u69 u69Var;
        v69 v69Var = this.d;
        Context context = this.c;
        if (i == 0) {
            vl5Var = ((e) v69Var).parentLayout;
            itb itbVar = new itb(context, vl5Var, 2);
            itbVar.setImportantForAccessibility(4);
            itbVar.x = v69Var;
            u69Var = itbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    u69Var = new xa0(context, true, true);
                } else {
                    View z62Var = new z62(context, (byte) 22);
                    z62Var.setTag(-33024);
                    u69Var = z62Var;
                }
            } else {
                u69 u69Var2 = new u69(v69Var, context);
                u69Var2.a(false);
                u69Var = u69Var2;
            }
        } else {
            xnb xnbVar = new xnb(context);
            xnbVar.setText(sc6.M0(2131751309, null));
            u69Var = xnbVar;
        }
        return new na9(u69Var);
    }
}
