package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bf2 extends df9 {
    public final Context c;
    public final cf2 d;

    public bf2(cf2 cf2Var, Context context) {
        this.d = cf2Var;
        this.c = context;
    }

    @Override
    public final int b() {
        int i;
        cf2 cf2Var = this.d;
        if (!cf2Var.d.isEmpty()) {
            i = cf2Var.n.size() + 1;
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        View view = zf9Var.a;
        int d = d(i);
        cf2 cf2Var = this.d;
        if (d != 0) {
            if (d != 1) {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) cf2Var.n.get(i - 3);
                    boolean contains = cf2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) cf2Var).currentAccount;
                    ((fc0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
            ((yk5) view).setText(jh6.M0(2131747480, null));
            return;
        }
        rtb rtbVar = (rtb) view;
        hxb.X(rtbVar.getTextView(), jwb.B6, null);
        int i3 = cf2Var.s;
        if (i3 == 1) {
            rtbVar.setText(jh6.M0(2131751106, null));
        } else if (i3 == 0) {
            rtbVar.setText(jh6.M0(2131751118, null));
        } else if (i3 == 2) {
            rtbVar.setText(jh6.M0(2131751388, null));
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return new zf9(new fc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                cf2 cf2Var = this.d;
                am.E2(cf2Var.r);
                frameLayout.addView(cf2Var.r);
                frameLayout.setLayoutParams(new lf9(-1, -2));
                return new zf9(frameLayout);
            }
            return new zf9(new yk5(context, 23));
        }
        return new zf9(new rtb(context));
    }
}
