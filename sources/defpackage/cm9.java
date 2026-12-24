package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cm9 extends to9 {
    public final Context c;
    public final gm9 d;

    public cm9(gm9 gm9Var, Context context) {
        this.d = gm9Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        gm9 gm9Var = this.d;
        int i2 = gm9Var.f;
        if (gm9Var.e < 0) {
            i = gm9Var.getMediaDataController().h.size();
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
        gm9 gm9Var = this.d;
        if (i == gm9Var.c) {
            return 2;
        }
        if (i == gm9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gm9 gm9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gm9Var.getMediaDataController().h.get(i - gm9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) gm9Var).currentAccount;
        boolean contains = str.contains(x57.e0(i2).T());
        i3 = ((e) gm9Var).currentAccount;
        ((rd0) vp9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        hx5 hx5Var;
        fm9 fm9Var;
        gm9 gm9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            hx5Var = ((e) gm9Var).parentLayout;
            mbc mbcVar = new mbc(context, hx5Var, 2);
            mbcVar.setImportantForAccessibility(4);
            mbcVar.y = gm9Var;
            fm9Var = mbcVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    fm9Var = new rd0(context, true, true);
                } else {
                    View na2Var = new na2(context, (byte) 22);
                    na2Var.setTag(-33024);
                    fm9Var = na2Var;
                }
            } else {
                fm9 fm9Var2 = new fm9(gm9Var, context);
                fm9Var2.a(false);
                fm9Var = fm9Var2;
            }
        } else {
            s5c s5cVar = new s5c(context);
            s5cVar.setText(xo6.M0(2131751275, null));
            fm9Var = s5cVar;
        }
        return new vp9(fm9Var);
    }
}
