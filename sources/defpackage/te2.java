package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class te2 extends yd9 {
    public final Context c;
    public final ue2 d;

    public te2(ue2 ue2Var, Context context) {
        this.d = ue2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        ue2 ue2Var = this.d;
        if (!ue2Var.d.isEmpty()) {
            i = ue2Var.n.size() + 1;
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
    public final void t(ue9 ue9Var, int i) {
        int i2;
        View view = ue9Var.a;
        int d = d(i);
        ue2 ue2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ue2Var.n.get(i - 3);
                    boolean contains = ue2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ue2Var).currentAccount;
                    ((vb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((pj5) view).setText(ag6.M0(2131747496, null));
            return;
        }
        tsb tsbVar = (tsb) view;
        jwb.X(tsbVar.getTextView(), lvb.B6, null);
        int i3 = ue2Var.s;
        if (i3 == 1) {
            tsbVar.setText(ag6.M0(2131751104, null));
        } else if (i3 == 0) {
            tsbVar.setText(ag6.M0(2131751116, null));
        } else if (i3 == 2) {
            tsbVar.setText(ag6.M0(2131751386, null));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new ue9(new vb0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                ue2 ue2Var = this.d;
                pl.D2(ue2Var.r);
                frameLayout.addView(ue2Var.r);
                frameLayout.setLayoutParams(new ge9(-1, -2));
                return new ue9(frameLayout);
            }
            return new ue9(new pj5(context, 23));
        }
        return new ue9(new tsb(context));
    }
}
