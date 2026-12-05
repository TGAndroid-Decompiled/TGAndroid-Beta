package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ab9 extends sd9 {
    public final Context c;
    public final eb9 d;

    public ab9(eb9 eb9Var, Context context) {
        this.d = eb9Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        eb9 eb9Var = this.d;
        int i2 = eb9Var.f;
        if (eb9Var.e < 0) {
            i = eb9Var.getMediaDataController().h.size();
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
        eb9 eb9Var = this.d;
        if (i == eb9Var.c) {
            return 2;
        }
        if (i == eb9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        eb9 eb9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) eb9Var.getMediaDataController().h.get(i - eb9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) eb9Var).currentAccount;
        boolean contains = str.contains(sw6.d0(i2).S());
        i3 = ((e) eb9Var).currentAccount;
        ((vb0) ue9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        zo5 zo5Var;
        db9 db9Var;
        eb9 eb9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            zo5Var = ((e) eb9Var).parentLayout;
            fyb fybVar = new fyb(context, zo5Var, 2);
            fybVar.setImportantForAccessibility(4);
            fybVar.x = eb9Var;
            db9Var = fybVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    db9Var = new vb0(context, true, true);
                } else {
                    View h82Var = new h82(context, (byte) 22);
                    h82Var.setTag(-33024);
                    db9Var = h82Var;
                }
            } else {
                db9 db9Var2 = new db9(eb9Var, context);
                db9Var2.a(false);
                db9Var = db9Var2;
            }
        } else {
            tsb tsbVar = new tsb(context);
            tsbVar.setText(ag6.M0(2131751309, null));
            db9Var = tsbVar;
        }
        return new ue9(db9Var);
    }
}
