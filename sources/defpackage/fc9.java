package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fc9 extends xe9 {
    public final Context c;
    public final jc9 d;

    public fc9(jc9 jc9Var, Context context) {
        this.d = jc9Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        jc9 jc9Var = this.d;
        int i2 = jc9Var.f;
        if (jc9Var.e < 0) {
            i = jc9Var.getMediaDataController().h.size();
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
        jc9 jc9Var = this.d;
        if (i == jc9Var.c) {
            return 2;
        }
        if (i == jc9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        jc9 jc9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) jc9Var.getMediaDataController().h.get(i - jc9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) jc9Var).currentAccount;
        boolean contains = str.contains(rx6.d0(i2).S());
        i3 = ((e) jc9Var).currentAccount;
        ((fc0) zf9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        iq5 iq5Var;
        ic9 ic9Var;
        jc9 jc9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            iq5Var = ((e) jc9Var).parentLayout;
            czb czbVar = new czb(context, iq5Var, 2);
            czbVar.setImportantForAccessibility(4);
            czbVar.x = jc9Var;
            ic9Var = czbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    ic9Var = new fc0(context, true, true);
                } else {
                    View n82Var = new n82(context, (byte) 22);
                    n82Var.setTag(-33024);
                    ic9Var = n82Var;
                }
            } else {
                ic9 ic9Var2 = new ic9(jc9Var, context);
                ic9Var2.a(false);
                ic9Var = ic9Var2;
            }
        } else {
            rtb rtbVar = new rtb(context);
            rtbVar.setText(jh6.M0(2131751311, null));
            ic9Var = rtbVar;
        }
        return new zf9(ic9Var);
    }
}
