package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class vb extends oec {
    public final byte Q;
    public final Object R;

    public vb(KeyEvent.Callback callback, tb9 tb9Var, Context context, int i, lhc lhcVar, ysb ysbVar, byte b) {
        super(tb9Var, context, i, 0, false, lhcVar, ysbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        oc6 oc6Var;
        tc6 tc6Var;
        switch (this.Q) {
            case 2:
                super.t(yc9Var, i);
                k98 k98Var = (k98) this.R;
                if (k98Var.E) {
                    View view = yc9Var.a;
                    if ((view instanceof oc6) && (tc6Var = (oc6Var = (oc6) view).L) != null && tc6Var.a == k98Var.y) {
                        oc6Var.a();
                        k98Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(yc9Var, i);
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i == 42) {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = ctb.L6;
                    ysbVar = ((e) bcVar).resourceProvider;
                    mi5 mi5Var = new mi5(parentActivity, i2, 21, 0, false, ysbVar);
                    mi5Var.setHeight(25);
                    return new yc9(mi5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                bh1 bh1Var = (bh1) obj;
                if (i == 42) {
                    mi5 mi5Var2 = new mi5(bh1Var.getParentActivity(), ctb.L6, 21, 0, false, bh1.B0(bh1Var));
                    mi5Var2.setHeight(25);
                    return new yc9(mi5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                hi9 hi9Var = (hi9) obj;
                if (i == 0) {
                    return new yc9(new mi5(hi9Var.getContext(), ctb.L6, 13, 12, 4, false, false, hi9Var.H0));
                }
                if (i == 42) {
                    return new yc9(new mi5(hi9Var.getContext(), ctb.L6, 13, 12, 4, false, true, hi9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                l4b l4bVar = (l4b) obj;
                if (i == 42) {
                    Activity parentActivity2 = l4bVar.getParentActivity();
                    int i3 = ctb.L6;
                    ysbVar2 = ((e) l4bVar).resourceProvider;
                    mi5 mi5Var3 = new mi5(parentActivity2, i3, 21, 0, false, ysbVar2);
                    mi5Var3.setHeight(25);
                    return new yc9(mi5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                vmb vmbVar = (vmb) obj;
                if (i == 42) {
                    Activity parentActivity3 = vmbVar.getParentActivity();
                    int i4 = ctb.L6;
                    ysbVar3 = ((e) vmbVar).resourceProvider;
                    mi5 mi5Var4 = new mi5(parentActivity3, i4, 21, 0, false, ysbVar3);
                    mi5Var4.setHeight(25);
                    return new yc9(mi5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(yc9 yc9Var) {
        oc6 oc6Var;
        tc6 tc6Var;
        switch (this.Q) {
            case 2:
                super.y(yc9Var);
                k98 k98Var = (k98) this.R;
                if (k98Var.E) {
                    View view = yc9Var.a;
                    if ((view instanceof oc6) && (tc6Var = (oc6Var = (oc6) view).L) != null && tc6Var.a == k98Var.y) {
                        oc6Var.a();
                        k98Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(yc9Var);
                return;
        }
    }

    public vb(c45 c45Var, tb9 tb9Var, Activity activity, int i, int i2, lhc lhcVar, ysb ysbVar, byte b) {
        super(tb9Var, activity, i, i2, true, lhcVar, ysbVar);
        this.Q = b;
        this.R = c45Var;
    }
}
