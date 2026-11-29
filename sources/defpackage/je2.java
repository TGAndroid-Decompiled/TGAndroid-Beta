package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class je2 extends aa9 {
    public final Context c;
    public final ke2 d;

    public je2(ke2 ke2Var, Context context) {
        this.d = ke2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        ke2 ke2Var = this.d;
        if (!ke2Var.d.isEmpty()) {
            i = ke2Var.n.size() + 1;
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        View view = xa9Var.a;
        int d = d(i);
        ke2 ke2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ke2Var.n.get(i - 3);
                    boolean contains = ke2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ke2Var).currentAccount;
                    ((xb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((fh5) view).setText(nd6.M0(2131747517, null));
            return;
        }
        job jobVar = (job) view;
        asb.X(jobVar.getTextView(), brb.B6, null);
        int i3 = ke2Var.s;
        if (i3 == 1) {
            jobVar.setText(nd6.M0(2131751080, null));
        } else if (i3 == 0) {
            jobVar.setText(nd6.M0(2131751092, null));
        } else if (i3 == 2) {
            jobVar.setText(nd6.M0(2131751362, null));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new xa9(new xb0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                ke2 ke2Var = this.d;
                hm.B2(ke2Var.r);
                frameLayout.addView(ke2Var.r);
                frameLayout.setLayoutParams(new ja9(-1, -2));
                return new xa9(frameLayout);
            }
            return new xa9(new fh5(context, 23));
        }
        return new xa9(new job(context));
    }
}
