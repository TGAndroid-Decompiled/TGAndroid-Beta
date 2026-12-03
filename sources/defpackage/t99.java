package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t99 extends lc9 {
    public final Context c;
    public final x99 d;

    public t99(x99 x99Var, Context context) {
        this.d = x99Var;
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
        x99 x99Var = this.d;
        int i2 = x99Var.f;
        if (x99Var.e < 0) {
            i = x99Var.getMediaDataController().h.size();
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
        x99 x99Var = this.d;
        if (i == x99Var.c) {
            return 2;
        }
        if (i == x99Var.e) {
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
        x99 x99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x99Var.getMediaDataController().h.get(i - x99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) x99Var).currentAccount;
        boolean contains = str.contains(iw6.d0(i2).S());
        i3 = ((e) x99Var).currentAccount;
        ((vb0) pd9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        so5 so5Var;
        w99 w99Var;
        x99 x99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            so5Var = ((e) x99Var).parentLayout;
            pwb pwbVar = new pwb(context, so5Var, 2);
            pwbVar.setImportantForAccessibility(4);
            pwbVar.x = x99Var;
            w99Var = pwbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    w99Var = new vb0(context, true, true);
                } else {
                    View i82Var = new i82(context, (byte) 22);
                    i82Var.setTag(-33024);
                    w99Var = i82Var;
                }
            } else {
                w99 w99Var2 = new w99(x99Var, context);
                w99Var2.a(false);
                w99Var = w99Var2;
            }
        } else {
            grb grbVar = new grb(context);
            grbVar.setText(qf6.M0(2131751309, null));
            w99Var = grbVar;
        }
        return new pd9(w99Var);
    }
}
