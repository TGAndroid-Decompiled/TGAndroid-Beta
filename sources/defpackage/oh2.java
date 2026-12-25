package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class oh2 extends zn9 {
    public final Context c;
    public final ph2 d;

    public oh2(ph2 ph2Var, Context context) {
        this.d = ph2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        ph2 ph2Var = this.d;
        if (!ph2Var.d.isEmpty()) {
            i = ph2Var.n.size() + 1;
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        View view = vo9Var.a;
        int d = d(i);
        ph2 ph2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ph2Var.n.get(i - 3);
                    boolean contains = ph2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ph2Var).currentAccount;
                    ((rd0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((tr5) view).setText(uo6.M0(2131747387, null));
            return;
        }
        m4c m4cVar = (m4c) view;
        f8c.X(m4cVar.getTextView(), d7c.v6, null);
        int i3 = ph2Var.s;
        if (i3 == 1) {
            m4cVar.setText(uo6.M0(2131751070, null));
        } else if (i3 == 0) {
            m4cVar.setText(uo6.M0(2131751082, null));
        } else if (i3 == 2) {
            m4cVar.setText(uo6.M0(2131751352, null));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new vo9(new rd0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                ph2 ph2Var = this.d;
                cn.F2(ph2Var.r);
                frameLayout.addView(ph2Var.r);
                frameLayout.setLayoutParams(new ho9(-1, -2));
                return new vo9(frameLayout);
            }
            return new vo9(new tr5(context, 23));
        }
        return new vo9(new m4c(context));
    }
}
