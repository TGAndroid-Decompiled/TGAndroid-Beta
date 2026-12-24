package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kf2 extends gi9 {
    public final Context c;
    public final lf2 d;

    public kf2(lf2 lf2Var, Context context) {
        this.d = lf2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        lf2 lf2Var = this.d;
        if (!lf2Var.d.isEmpty()) {
            i = lf2Var.n.size() + 1;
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        View view = cj9Var.a;
        int d = d(i);
        lf2 lf2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) lf2Var.n.get(i - 3);
                    boolean contains = lf2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) lf2Var).currentAccount;
                    ((gc0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((jm5) view).setText(wi6.M0(2131747415, null));
            return;
        }
        wxb wxbVar = (wxb) view;
        r1c.X(wxbVar.getTextView(), p0c.v6, null);
        int i3 = lf2Var.s;
        if (i3 == 1) {
            wxbVar.setText(wi6.M0(2131751103, null));
        } else if (i3 == 0) {
            wxbVar.setText(wi6.M0(2131751115, null));
        } else if (i3 == 2) {
            wxbVar.setText(wi6.M0(2131751385, null));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new cj9(new gc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                lf2 lf2Var = this.d;
                bm.F2(lf2Var.r);
                frameLayout.addView(lf2Var.r);
                frameLayout.setLayoutParams(new oi9(-1, -2));
                return new cj9(frameLayout);
            }
            return new cj9(new jm5(context, 23));
        }
        return new cj9(new wxb(context));
    }
}
