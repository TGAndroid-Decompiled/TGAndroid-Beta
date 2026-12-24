package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class if9 extends ai9 {
    public final Context c;
    public final mf9 d;

    public if9(mf9 mf9Var, Context context) {
        this.d = mf9Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        mf9 mf9Var = this.d;
        int i2 = mf9Var.f;
        if (mf9Var.e < 0) {
            i = mf9Var.getMediaDataController().h.size();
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
        mf9 mf9Var = this.d;
        if (i == mf9Var.c) {
            return 2;
        }
        if (i == mf9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        mf9 mf9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) mf9Var.getMediaDataController().h.get(i - mf9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) mf9Var).currentAccount;
        boolean contains = str.contains(uz6.e0(i2).T());
        i3 = ((e) mf9Var).currentAccount;
        ((gc0) cj9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        tr5 tr5Var;
        lf9 lf9Var;
        mf9 mf9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            tr5Var = ((e) mf9Var).parentLayout;
            p3c p3cVar = new p3c(context, tr5Var, 2);
            p3cVar.setImportantForAccessibility(4);
            p3cVar.y = mf9Var;
            lf9Var = p3cVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    lf9Var = new gc0(context, true, true);
                } else {
                    View i82Var = new i82(context, (byte) 22);
                    i82Var.setTag(-33024);
                    lf9Var = i82Var;
                }
            } else {
                lf9 lf9Var2 = new lf9(mf9Var, context);
                lf9Var2.a(false);
                lf9Var = lf9Var2;
            }
        } else {
            wxb wxbVar = new wxb(context);
            wxbVar.setText(wi6.M0(2131751308, null));
            lf9Var = wxbVar;
        }
        return new cj9(lf9Var);
    }
}
