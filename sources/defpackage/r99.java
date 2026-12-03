package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r99 extends kc9 {
    public final Context c;
    public final v99 d;

    public r99(v99 v99Var, Context context) {
        this.d = v99Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        v99 v99Var = this.d;
        int i2 = v99Var.f;
        if (v99Var.e < 0) {
            i = v99Var.getMediaDataController().h.size();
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
        v99 v99Var = this.d;
        if (i == v99Var.c) {
            return 2;
        }
        if (i == v99Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        v99 v99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) v99Var.getMediaDataController().h.get(i - v99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) v99Var).currentAccount;
        boolean contains = str.contains(gw6.d0(i2).S());
        i3 = ((e) v99Var).currentAccount;
        ((ub0) od9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        qo5 qo5Var;
        u99 u99Var;
        v99 v99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            qo5Var = ((e) v99Var).parentLayout;
            pwb pwbVar = new pwb(context, qo5Var, 2);
            pwbVar.setImportantForAccessibility(4);
            pwbVar.x = v99Var;
            u99Var = pwbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    u99Var = new ub0(context, true, true);
                } else {
                    View h82Var = new h82(context, (byte) 22);
                    h82Var.setTag(-33024);
                    u99Var = h82Var;
                }
            } else {
                u99 u99Var2 = new u99(v99Var, context);
                u99Var2.a(false);
                u99Var = u99Var2;
            }
        } else {
            frb frbVar = new frb(context);
            frbVar.setText(of6.M0(2131751309, null));
            u99Var = frbVar;
        }
        return new od9(u99Var);
    }
}
