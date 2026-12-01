package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b99 extends tb9 {
    public final Context c;
    public final f99 d;

    public b99(f99 f99Var, Context context) {
        this.d = f99Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        f99 f99Var = this.d;
        int i2 = f99Var.f;
        if (f99Var.e < 0) {
            i = f99Var.getMediaDataController().h.size();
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
        f99 f99Var = this.d;
        if (i == f99Var.c) {
            return 2;
        }
        if (i == f99Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        f99 f99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) f99Var.getMediaDataController().h.get(i - f99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) f99Var).currentAccount;
        boolean contains = str.contains(nv6.d0(i2).S());
        i3 = ((e) f99Var).currentAccount;
        ((hb0) zc9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        wn5 wn5Var;
        e99 e99Var;
        f99 f99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            wn5Var = ((e) f99Var).parentLayout;
            xvb xvbVar = new xvb(context, wn5Var, 2);
            xvbVar.setImportantForAccessibility(4);
            xvbVar.x = f99Var;
            e99Var = xvbVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    e99Var = new hb0(context, true, true);
                } else {
                    View u72Var = new u72(context, (byte) 22);
                    u72Var.setTag(-33024);
                    e99Var = u72Var;
                }
            } else {
                e99 e99Var2 = new e99(f99Var, context);
                e99Var2.a(false);
                e99Var = e99Var2;
            }
        } else {
            nqb nqbVar = new nqb(context);
            nqbVar.setText(ue6.M0(2131751309, null));
            e99Var = nqbVar;
        }
        return new zc9(e99Var);
    }
}
