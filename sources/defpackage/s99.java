package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s99 extends lc9 {
    public final Context c;
    public final w99 d;

    public s99(w99 w99Var, Context context) {
        this.d = w99Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        w99 w99Var = this.d;
        int i2 = w99Var.f;
        if (w99Var.e < 0) {
            i = w99Var.getMediaDataController().h.size();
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
        w99 w99Var = this.d;
        if (i == w99Var.c) {
            return 2;
        }
        if (i == w99Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        w99 w99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) w99Var.getMediaDataController().h.get(i - w99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) w99Var).currentAccount;
        boolean contains = str.contains(hw6.d0(i2).S());
        i3 = ((e) w99Var).currentAccount;
        ((ub0) pd9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ro5 ro5Var;
        v99 v99Var;
        w99 w99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            ro5Var = ((e) w99Var).parentLayout;
            qwb qwbVar = new qwb(context, ro5Var, 2);
            qwbVar.setImportantForAccessibility(4);
            qwbVar.x = w99Var;
            v99Var = qwbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    v99Var = new ub0(context, true, true);
                } else {
                    View h82Var = new h82(context, (byte) 22);
                    h82Var.setTag(-33024);
                    v99Var = h82Var;
                }
            } else {
                v99 v99Var2 = new v99(w99Var, context);
                v99Var2.a(false);
                v99Var = v99Var2;
            }
        } else {
            grb grbVar = new grb(context);
            grbVar.setText(pf6.M0(2131751309, null));
            v99Var = grbVar;
        }
        return new pd9(v99Var);
    }
}
