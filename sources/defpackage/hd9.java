package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hd9 extends zf9 {
    public final Context c;
    public final ld9 d;

    public hd9(ld9 ld9Var, Context context) {
        this.d = ld9Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        ld9 ld9Var = this.d;
        int i2 = ld9Var.f;
        if (ld9Var.e < 0) {
            i = ld9Var.getMediaDataController().h.size();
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
        ld9 ld9Var = this.d;
        if (i == ld9Var.c) {
            return 2;
        }
        if (i == ld9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        ld9 ld9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ld9Var.getMediaDataController().h.get(i - ld9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) ld9Var).currentAccount;
        boolean contains = str.contains(my6.d0(i2).S());
        i3 = ((e) ld9Var).currentAccount;
        ((gc0) bh9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        dr5 dr5Var;
        kd9 kd9Var;
        ld9 ld9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            dr5Var = ((e) ld9Var).parentLayout;
            u0c u0cVar = new u0c(context, dr5Var, 2);
            u0cVar.setImportantForAccessibility(4);
            u0cVar.y = ld9Var;
            kd9Var = u0cVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    kd9Var = new gc0(context, true, true);
                } else {
                    View n82Var = new n82(context, (byte) 22);
                    n82Var.setTag(-33024);
                    kd9Var = n82Var;
                }
            } else {
                kd9 kd9Var2 = new kd9(ld9Var, context);
                kd9Var2.a(false);
                kd9Var = kd9Var2;
            }
        } else {
            fvb fvbVar = new fvb(context);
            fvbVar.setText(fi6.M0(2131751311, null));
            kd9Var = fvbVar;
        }
        return new bh9(kd9Var);
    }
}
