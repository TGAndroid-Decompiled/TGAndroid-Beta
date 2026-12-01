package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class vb extends qec {
    public final byte Q;
    public final Object R;

    public vb(KeyEvent.Callback callback, ub9 ub9Var, Context context, int i, ohc ohcVar, atb atbVar, byte b) {
        super(ub9Var, context, i, 0, false, ohcVar, atbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        nc6 nc6Var;
        sc6 sc6Var;
        switch (this.Q) {
            case 2:
                super.t(zc9Var, i);
                l98 l98Var = (l98) this.R;
                if (l98Var.E) {
                    View view = zc9Var.a;
                    if ((view instanceof nc6) && (sc6Var = (nc6Var = (nc6) view).L) != null && sc6Var.a == l98Var.y) {
                        nc6Var.a();
                        l98Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(zc9Var, i);
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i == 42) {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = etb.L6;
                    atbVar = ((e) bcVar).resourceProvider;
                    li5 li5Var = new li5(parentActivity, i2, 21, 0, false, atbVar);
                    li5Var.setHeight(25);
                    return new zc9(li5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                bh1 bh1Var = (bh1) obj;
                if (i == 42) {
                    li5 li5Var2 = new li5(bh1Var.getParentActivity(), etb.L6, 21, 0, false, bh1.C0(bh1Var));
                    li5Var2.setHeight(25);
                    return new zc9(li5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                hi9 hi9Var = (hi9) obj;
                if (i == 0) {
                    return new zc9(new li5(hi9Var.getContext(), etb.L6, 13, 12, 4, false, false, hi9Var.H0));
                }
                if (i == 42) {
                    return new zc9(new li5(hi9Var.getContext(), etb.L6, 13, 12, 4, false, true, hi9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                m4b m4bVar = (m4b) obj;
                if (i == 42) {
                    Activity parentActivity2 = m4bVar.getParentActivity();
                    int i3 = etb.L6;
                    atbVar2 = ((e) m4bVar).resourceProvider;
                    li5 li5Var3 = new li5(parentActivity2, i3, 21, 0, false, atbVar2);
                    li5Var3.setHeight(25);
                    return new zc9(li5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                wmb wmbVar = (wmb) obj;
                if (i == 42) {
                    Activity parentActivity3 = wmbVar.getParentActivity();
                    int i4 = etb.L6;
                    atbVar3 = ((e) wmbVar).resourceProvider;
                    li5 li5Var4 = new li5(parentActivity3, i4, 21, 0, false, atbVar3);
                    li5Var4.setHeight(25);
                    return new zc9(li5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(zc9 zc9Var) {
        nc6 nc6Var;
        sc6 sc6Var;
        switch (this.Q) {
            case 2:
                super.y(zc9Var);
                l98 l98Var = (l98) this.R;
                if (l98Var.E) {
                    View view = zc9Var.a;
                    if ((view instanceof nc6) && (sc6Var = (nc6Var = (nc6) view).L) != null && sc6Var.a == l98Var.y) {
                        nc6Var.a();
                        l98Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(zc9Var);
                return;
        }
    }

    public vb(b45 b45Var, ub9 ub9Var, Activity activity, int i, int i2, ohc ohcVar, atb atbVar, byte b) {
        super(ub9Var, activity, i, i2, true, ohcVar, atbVar);
        this.Q = b;
        this.R = b45Var;
    }
}
