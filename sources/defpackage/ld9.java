package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ld9 extends dg9 {
    public final Context c;
    public final pd9 d;

    public ld9(pd9 pd9Var, Context context) {
        this.d = pd9Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        pd9 pd9Var = this.d;
        int i2 = pd9Var.f;
        if (pd9Var.e < 0) {
            i = pd9Var.getMediaDataController().h.size();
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
        pd9 pd9Var = this.d;
        if (i == pd9Var.c) {
            return 2;
        }
        if (i == pd9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        pd9 pd9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) pd9Var.getMediaDataController().h.get(i - pd9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) pd9Var).currentAccount;
        boolean contains = str.contains(qy6.d0(i2).S());
        i3 = ((e) pd9Var).currentAccount;
        ((gc0) fh9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        gr5 gr5Var;
        od9 od9Var;
        pd9 pd9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            gr5Var = ((e) pd9Var).parentLayout;
            d1c d1cVar = new d1c(context, gr5Var, 2);
            d1cVar.setImportantForAccessibility(4);
            d1cVar.y = pd9Var;
            od9Var = d1cVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    od9Var = new gc0(context, true, true);
                } else {
                    View n82Var = new n82(context, (byte) 22);
                    n82Var.setTag(-33024);
                    od9Var = n82Var;
                }
            } else {
                od9 od9Var2 = new od9(pd9Var, context);
                od9Var2.a(false);
                od9Var = od9Var2;
            }
        } else {
            ovb ovbVar = new ovb(context);
            ovbVar.setText(ii6.M0(2131751311, null));
            od9Var = ovbVar;
        }
        return new fh9(od9Var);
    }
}
