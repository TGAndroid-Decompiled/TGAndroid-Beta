package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class md2 extends xa9 {
    public final Context c;
    public final nd2 d;

    public md2(nd2 nd2Var, Context context) {
        this.d = nd2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        nd2 nd2Var = this.d;
        if (!nd2Var.d.isEmpty()) {
            i = nd2Var.n.size() + 1;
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
    public final void t(ub9 ub9Var, int i) {
        int i2;
        View view = ub9Var.a;
        int d = d(i);
        nd2 nd2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nd2Var.n.get(i - 3);
                    boolean contains = nd2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) nd2Var).currentAccount;
                    ((xa0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((oh5) view).setText(xd6.M0(2131747541, null));
            return;
        }
        fpb fpbVar = (fpb) view;
        vsb.X(fpbVar.getTextView(), xrb.B6, null);
        int i3 = nd2Var.s;
        if (i3 == 1) {
            fpbVar.setText(xd6.M0(2131751104, null));
        } else if (i3 == 0) {
            fpbVar.setText(xd6.M0(2131751116, null));
        } else if (i3 == 2) {
            fpbVar.setText(xd6.M0(2131751386, null));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new ub9(new xa0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                nd2 nd2Var = this.d;
                hl.C2(nd2Var.r);
                frameLayout.addView(nd2Var.r);
                frameLayout.setLayoutParams(new gb9(-1, -2));
                return new ub9(frameLayout);
            }
            return new ub9(new oh5(context, 23));
        }
        return new ub9(new fpb(context));
    }
}
