package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ik9 extends an9 {
    public final Context c;
    public final mk9 d;

    public ik9(mk9 mk9Var, Context context) {
        this.d = mk9Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        mk9 mk9Var = this.d;
        int i2 = mk9Var.f;
        if (mk9Var.e < 0) {
            i = mk9Var.getMediaDataController().h.size();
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
        mk9 mk9Var = this.d;
        if (i == mk9Var.c) {
            return 2;
        }
        if (i == mk9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        mk9 mk9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) mk9Var.getMediaDataController().h.get(i - mk9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) mk9Var).currentAccount;
        boolean contains = str.contains(l47.d0(i2).S());
        i3 = ((e) mk9Var).currentAccount;
        ((rc0) co9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        aw5 aw5Var;
        lk9 lk9Var;
        mk9 mk9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            aw5Var = ((e) mk9Var).parentLayout;
            k9c k9cVar = new k9c(context, aw5Var, 2);
            k9cVar.setImportantForAccessibility(4);
            k9cVar.y = mk9Var;
            lk9Var = k9cVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    lk9Var = new rc0(context, true, true);
                } else {
                    View q92Var = new q92(context, (byte) 22);
                    q92Var.setTag(-33024);
                    lk9Var = q92Var;
                }
            } else {
                lk9 lk9Var2 = new lk9(mk9Var, context);
                lk9Var2.a(false);
                lk9Var = lk9Var2;
            }
        } else {
            r3c r3cVar = new r3c(context);
            r3cVar.setText(on6.M0(2131751311, null));
            lk9Var = r3cVar;
        }
        return new co9(lk9Var);
    }
}
