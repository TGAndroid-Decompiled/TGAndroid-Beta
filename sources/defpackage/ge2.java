package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ge2 extends yb9 {
    public final Context c;
    public final he2 d;

    public ge2(he2 he2Var, Context context) {
        this.d = he2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        he2 he2Var = this.d;
        if (!he2Var.d.isEmpty()) {
            i = he2Var.n.size() + 1;
        } else {
            i = 0;
        }
        return i + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        View view = vc9Var.a;
        int d = d(i);
        he2 he2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) he2Var.n.get(i - 3);
                    boolean contains = he2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) he2Var).currentAccount;
                    ((hb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((li5) view).setText(ue6.M0(2131747541, null));
            return;
        }
        iqb iqbVar = (iqb) view;
        xtb.X(iqbVar.getTextView(), zsb.B6, null);
        int i3 = he2Var.s;
        if (i3 == 1) {
            iqbVar.setText(ue6.M0(2131751104, null));
        } else if (i3 == 0) {
            iqbVar.setText(ue6.M0(2131751116, null));
        } else if (i3 == 2) {
            iqbVar.setText(ue6.M0(2131751386, null));
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new vc9(new hb0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                he2 he2Var = this.d;
                gl.C2(he2Var.r);
                frameLayout.addView(he2Var.r);
                frameLayout.setLayoutParams(new hc9(-1, -2));
                return new vc9(frameLayout);
            }
            return new vc9(new li5(context, 23));
        }
        return new vc9(new iqb(context));
    }
}
