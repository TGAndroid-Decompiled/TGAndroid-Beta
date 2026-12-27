package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class bp3 extends UndoView {
    public final zp3 n0;

    public bp3(zp3 zp3Var, Activity activity) {
        super(activity);
        this.n0 = zp3Var;
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            yp3[] yp3VarArr = this.n0.i0;
            if (i < yp3VarArr.length) {
                if (yp3VarArr[i].y.k()) {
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
        zp3 zp3Var = this.n0;
        zp3Var.c5(true, true);
        if (zp3Var.W1 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < zp3Var.W1.size()) {
                    if (((TLRPC.Dialog) zp3Var.W1.get(i2)).id == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                zp3Var.i0[0].d.f();
                an.h3(new ps7(this, i2, (TLRPC.Dialog) zp3Var.W1.remove(i2), (byte) 18));
            } else {
                zp3Var.c5(false, true);
            }
        }
        zp3Var.P2();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zp3 zp3Var = this.n0;
        UndoView[] undoViewArr = zp3Var.C0;
        if (this == undoViewArr[0]) {
            UndoView undoView = undoViewArr[1];
            if (undoView == null || undoView.getVisibility() != 0) {
                zp3Var.z1 = Math.max(0.0f, (an.M(8.0f) + getMeasuredHeight()) - f);
                zp3Var.C5();
            }
        }
    }
}
