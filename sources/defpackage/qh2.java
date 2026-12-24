package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qh2 extends zo9 {
    public final Context c;
    public final rh2 d;

    public qh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        rh2 rh2Var = this.d;
        if (!rh2Var.d.isEmpty()) {
            i = rh2Var.n.size() + 1;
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        View view = vp9Var.a;
        int d = d(i);
        rh2 rh2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rh2Var.n.get(i - 3);
                    boolean contains = rh2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) rh2Var).currentAccount;
                    ((rd0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((xr5) view).setText(xo6.M0(2131747384, null));
            return;
        }
        s5c s5cVar = (s5c) view;
        n9c.X(s5cVar.getTextView(), l8c.v6, null);
        int i3 = rh2Var.s;
        if (i3 == 1) {
            s5cVar.setText(xo6.M0(2131751070, null));
        } else if (i3 == 0) {
            s5cVar.setText(xo6.M0(2131751082, null));
        } else if (i3 == 2) {
            s5cVar.setText(xo6.M0(2131751352, null));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new vp9(new rd0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                rh2 rh2Var = this.d;
                cn.F2(rh2Var.r);
                frameLayout.addView(rh2Var.r);
                frameLayout.setLayoutParams(new hp9(-1, -2));
                return new vp9(frameLayout);
            }
            return new vp9(new xr5(context, 23));
        }
        return new vp9(new s5c(context));
    }
}
