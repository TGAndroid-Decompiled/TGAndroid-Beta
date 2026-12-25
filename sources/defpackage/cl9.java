package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cl9 extends tn9 {
    public final Context c;
    public final gl9 d;

    public cl9(gl9 gl9Var, Context context) {
        this.d = gl9Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        int i;
        gl9 gl9Var = this.d;
        int i2 = gl9Var.f;
        if (gl9Var.e < 0) {
            i = gl9Var.getMediaDataController().h.size();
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
        gl9 gl9Var = this.d;
        if (i == gl9Var.c) {
            return 2;
        }
        if (i == gl9Var.e) {
            return 3;
        }
        if (i != b() - 1) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        gl9 gl9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gl9Var.getMediaDataController().h.get(i - gl9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) gl9Var).currentAccount;
        boolean contains = str.contains(i57.e0(i2).T());
        i3 = ((e) gl9Var).currentAccount;
        ((rd0) vo9Var.a).a(tL_availableReaction, contains, i3);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        dx5 dx5Var;
        fl9 fl9Var;
        gl9 gl9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            dx5Var = ((e) gl9Var).parentLayout;
            dac dacVar = new dac(context, dx5Var, 2);
            dacVar.setImportantForAccessibility(4);
            dacVar.y = gl9Var;
            fl9Var = dacVar;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    fl9Var = new rd0(context, true, true);
                } else {
                    View la2Var = new la2(context, (byte) 22);
                    la2Var.setTag(-33024);
                    fl9Var = la2Var;
                }
            } else {
                fl9 fl9Var2 = new fl9(gl9Var, context);
                fl9Var2.a(false);
                fl9Var = fl9Var2;
            }
        } else {
            m4c m4cVar = new m4c(context);
            m4cVar.setText(uo6.M0(2131751275, null));
            fl9Var = m4cVar;
        }
        return new vo9(fl9Var);
    }
}
