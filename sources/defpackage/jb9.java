package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jb9 extends be9 {
    public final Context c;
    public final nb9 d;

    public jb9(nb9 nb9Var, Context context) {
        this.d = nb9Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        nb9 nb9Var = this.d;
        int i2 = nb9Var.f;
        if (nb9Var.e < 0) {
            i = nb9Var.getMediaDataController().h.size();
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
        nb9 nb9Var = this.d;
        if (i == nb9Var.c) {
            return 2;
        }
        if (i == nb9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        nb9 nb9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nb9Var.getMediaDataController().h.get(i - nb9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) nb9Var).currentAccount;
        boolean contains = str.contains(yw6.d0(i2).S());
        i3 = ((e) nb9Var).currentAccount;
        ((ac0) ef9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        fp5 fp5Var;
        mb9 mb9Var;
        nb9 nb9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            fp5Var = ((e) nb9Var).parentLayout;
            myb mybVar = new myb(context, fp5Var, 2);
            mybVar.setImportantForAccessibility(4);
            mybVar.x = nb9Var;
            mb9Var = mybVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    mb9Var = new ac0(context, true, true);
                } else {
                    View m82Var = new m82(context, (byte) 22);
                    m82Var.setTag(-33024);
                    mb9Var = m82Var;
                }
            } else {
                mb9 mb9Var2 = new mb9(nb9Var, context);
                mb9Var2.a(false);
                mb9Var = mb9Var2;
            }
        } else {
            atb atbVar = new atb(context);
            atbVar.setText(fg6.M0(2131751310, null));
            mb9Var = atbVar;
        }
        return new ef9(mb9Var);
    }
}
