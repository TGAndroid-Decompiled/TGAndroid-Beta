package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class oc9 extends gf9 {
    public final Context c;
    public final sc9 d;

    public oc9(sc9 sc9Var, Context context) {
        this.d = sc9Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        sc9 sc9Var = this.d;
        int i2 = sc9Var.f;
        if (sc9Var.e < 0) {
            i = sc9Var.getMediaDataController().h.size();
        } else {
            i = 0;
        }
        return i2 + i + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        sc9 sc9Var = this.d;
        if (i == sc9Var.c) {
            return 2;
        }
        if (i == sc9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        sc9 sc9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sc9Var.getMediaDataController().h.get(i - sc9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) sc9Var).currentAccount;
        boolean contains = str.contains(dy6.d0(i2).S());
        i3 = ((e) sc9Var).currentAccount;
        ((fc0) ig9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        jq5 jq5Var;
        rc9 rc9Var;
        sc9 sc9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            jq5Var = ((e) sc9Var).parentLayout;
            gzb gzbVar = new gzb(context, jq5Var, 2);
            gzbVar.setImportantForAccessibility(4);
            gzbVar.x = sc9Var;
            rc9Var = gzbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    rc9Var = new fc0(context, true, true);
                } else {
                    View q82Var = new q82(context, (byte) 22);
                    q82Var.setTag(-33024);
                    rc9Var = q82Var;
                }
            } else {
                rc9 rc9Var2 = new rc9(sc9Var, context);
                rc9Var2.a(false);
                rc9Var = rc9Var2;
            }
        } else {
            wtb wtbVar = new wtb(context);
            wtbVar.setText(kh6.M0(2131751310, null));
            rc9Var = wtbVar;
        }
        return new ig9(rc9Var);
    }
}
