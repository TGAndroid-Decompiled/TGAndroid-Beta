package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kd9 extends cg9 {
    public final Context c;
    public final od9 d;

    public kd9(od9 od9Var, Context context) {
        this.d = od9Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        od9 od9Var = this.d;
        int i2 = od9Var.f;
        if (od9Var.e < 0) {
            i = od9Var.getMediaDataController().h.size();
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
        od9 od9Var = this.d;
        if (i == od9Var.c) {
            return 2;
        }
        if (i == od9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        od9 od9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) od9Var.getMediaDataController().h.get(i - od9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) od9Var).currentAccount;
        boolean contains = str.contains(py6.d0(i2).S());
        i3 = ((e) od9Var).currentAccount;
        ((gc0) eh9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        fr5 fr5Var;
        nd9 nd9Var;
        od9 od9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            fr5Var = ((e) od9Var).parentLayout;
            b1c b1cVar = new b1c(context, fr5Var, 2);
            b1cVar.setImportantForAccessibility(4);
            b1cVar.y = od9Var;
            nd9Var = b1cVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    nd9Var = new gc0(context, true, true);
                } else {
                    View n82Var = new n82(context, (byte) 22);
                    n82Var.setTag(-33024);
                    nd9Var = n82Var;
                }
            } else {
                nd9 nd9Var2 = new nd9(od9Var, context);
                nd9Var2.a(false);
                nd9Var = nd9Var2;
            }
        } else {
            mvb mvbVar = new mvb(context);
            mvbVar.setText(hi6.M0(2131751311, null));
            nd9Var = mvbVar;
        }
        return new eh9(nd9Var);
    }
}
