package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class ip3 extends UndoView {
    public final gq3 n0;

    public ip3(gq3 gq3Var, Activity activity) {
        super(activity);
        this.n0 = gq3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            fq3[] fq3VarArr = this.n0.i0;
            if (i < fq3VarArr.length) {
                if (fq3VarArr[i].y.k()) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    @Override
    public final void g(int i, long j) {
        if (i != 1 && i != 27) {
            return;
        }
        gq3 gq3Var = this.n0;
        gq3Var.c5(true, true);
        if (gq3Var.W1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < gq3Var.W1.size()) {
                    if (((TLRPC.Dialog) gq3Var.W1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                gq3Var.i0[0].d.f();
                cn.g3(new us7(this, i2, (TLRPC.Dialog) gq3Var.W1.remove(i2), (byte) 18));
            } else {
                gq3Var.c5(false, true);
            }
        }
        gq3Var.P2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gq3 gq3Var = this.n0;
        UndoView[] undoViewArr = gq3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                gq3Var.z1 = Math.max(0.0f, (cn.M(8.0f) + getMeasuredHeight()) - f);
                gq3Var.C5();
            }
        }
    }
}
