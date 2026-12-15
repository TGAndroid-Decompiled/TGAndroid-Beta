package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nd9 extends fg9 {
    public final Context c;
    public final rd9 d;

    public nd9(rd9 rd9Var, Context context) {
        this.d = rd9Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        rd9 rd9Var = this.d;
        int i2 = rd9Var.f;
        if (rd9Var.e < 0) {
            i = rd9Var.getMediaDataController().h.size();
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
        rd9 rd9Var = this.d;
        if (i == rd9Var.c) {
            return 2;
        }
        if (i == rd9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        rd9 rd9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rd9Var.getMediaDataController().h.get(i - rd9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) rd9Var).currentAccount;
        boolean contains = str.contains(sy6.d0(i2).S());
        i3 = ((e) rd9Var).currentAccount;
        ((gc0) hh9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ir5 ir5Var;
        qd9 qd9Var;
        rd9 rd9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            ir5Var = ((e) rd9Var).parentLayout;
            f1c f1cVar = new f1c(context, ir5Var, 2);
            f1cVar.setImportantForAccessibility(4);
            f1cVar.y = rd9Var;
            qd9Var = f1cVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    qd9Var = new gc0(context, true, true);
                } else {
                    View n82Var = new n82(context, (byte) 22);
                    n82Var.setTag(-33024);
                    qd9Var = n82Var;
                }
            } else {
                qd9 qd9Var2 = new qd9(rd9Var, context);
                qd9Var2.a(false);
                qd9Var = qd9Var2;
            }
        } else {
            qvb qvbVar = new qvb(context);
            qvbVar.setText(ki6.M0(2131751311, null));
            qd9Var = qvbVar;
        }
        return new hh9(qd9Var);
    }
}
