package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ue2 extends sc9 {
    public final Context c;
    public final ve2 d;

    public ue2(ve2 ve2Var, Context context) {
        this.d = ve2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        ve2 ve2Var = this.d;
        if (!ve2Var.d.isEmpty()) {
            i = ve2Var.n.size() + 1;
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        View view = pd9Var.a;
        int d = d(i);
        ve2 ve2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ve2Var.n.get(i - 3);
                    boolean contains = ve2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ve2Var).currentAccount;
                    ((vb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((hj5) view).setText(qf6.M0(2131747536, null));
            return;
        }
        grb grbVar = (grb) view;
        uub.X(grbVar.getTextView(), wtb.B6, null);
        int i3 = ve2Var.s;
        if (i3 == 1) {
            grbVar.setText(qf6.M0(2131751104, null));
        } else if (i3 == 0) {
            grbVar.setText(qf6.M0(2131751116, null));
        } else if (i3 == 2) {
            grbVar.setText(qf6.M0(2131751386, null));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new pd9(new vb0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                ve2 ve2Var = this.d;
                pl.D2(ve2Var.r);
                frameLayout.addView(ve2Var.r);
                frameLayout.setLayoutParams(new bd9(-1, -2));
                return new pd9(frameLayout);
            }
            return new pd9(new hj5(context, 23));
        }
        return new pd9(new grb(context));
    }
}
