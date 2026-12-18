package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mg2 extends gn9 {
    public final Context c;
    public final ng2 d;

    public mg2(ng2 ng2Var, Context context) {
        this.d = ng2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        ng2 ng2Var = this.d;
        if (!ng2Var.d.isEmpty()) {
            i = ng2Var.n.size() + 1;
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
    public final void t(co9 co9Var, int i) {
        int i2;
        View view = co9Var.a;
        int d = d(i);
        ng2 ng2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ng2Var.n.get(i - 3);
                    boolean contains = ng2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ng2Var).currentAccount;
                    ((rc0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((qq5) view).setText(on6.M0(2131747428, null));
            return;
        }
        r3c r3cVar = (r3c) view;
        m7c.X(r3cVar.getTextView(), j6c.v6, null);
        int i3 = ng2Var.s;
        if (i3 == 1) {
            r3cVar.setText(on6.M0(2131751106, null));
        } else if (i3 == 0) {
            r3cVar.setText(on6.M0(2131751118, null));
        } else if (i3 == 2) {
            r3cVar.setText(on6.M0(2131751388, null));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new co9(new rc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                ng2 ng2Var = this.d;
                cm.E2(ng2Var.r);
                frameLayout.addView(ng2Var.r);
                frameLayout.setLayoutParams(new on9(-1, -2));
                return new co9(frameLayout);
            }
            return new co9(new qq5(context, 23));
        }
        return new co9(new r3c(context));
    }
}
