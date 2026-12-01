package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class vb extends lec {
    public final byte Q;
    public final Object R;

    public vb(KeyEvent.Callback callback, qb9 qb9Var, Context context, int i, ihc ihcVar, vsb vsbVar, byte b) {
        super(qb9Var, context, i, 0, false, ihcVar, vsbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        nc6 nc6Var;
        sc6 sc6Var;
        switch (this.Q) {
            case 2:
                super.t(vc9Var, i);
                h98 h98Var = (h98) this.R;
                if (h98Var.E) {
                    View view = vc9Var.a;
                    if ((view instanceof nc6) && (sc6Var = (nc6Var = (nc6) view).L) != null && sc6Var.a == h98Var.y) {
                        nc6Var.a();
                        h98Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(vc9Var, i);
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        vsb vsbVar;
        vsb vsbVar2;
        vsb vsbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i == 42) {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = zsb.L6;
                    vsbVar = ((e) bcVar).resourceProvider;
                    li5 li5Var = new li5(parentActivity, i2, 21, 0, false, vsbVar);
                    li5Var.setHeight(25);
                    return new vc9(li5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                bh1 bh1Var = (bh1) obj;
                if (i == 42) {
                    li5 li5Var2 = new li5(bh1Var.getParentActivity(), zsb.L6, 21, 0, false, bh1.B0(bh1Var));
                    li5Var2.setHeight(25);
                    return new vc9(li5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                ei9 ei9Var = (ei9) obj;
                if (i == 0) {
                    return new vc9(new li5(ei9Var.getContext(), zsb.L6, 13, 12, 4, false, false, ei9Var.H0));
                }
                if (i == 42) {
                    return new vc9(new li5(ei9Var.getContext(), zsb.L6, 13, 12, 4, false, true, ei9Var.H0));
                }
                return super.x(viewGroup, i);
            case 4:
                i4b i4bVar = (i4b) obj;
                if (i == 42) {
                    Activity parentActivity2 = i4bVar.getParentActivity();
                    int i3 = zsb.L6;
                    vsbVar2 = ((e) i4bVar).resourceProvider;
                    li5 li5Var3 = new li5(parentActivity2, i3, 21, 0, false, vsbVar2);
                    li5Var3.setHeight(25);
                    return new vc9(li5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                smb smbVar = (smb) obj;
                if (i == 42) {
                    Activity parentActivity3 = smbVar.getParentActivity();
                    int i4 = zsb.L6;
                    vsbVar3 = ((e) smbVar).resourceProvider;
                    li5 li5Var4 = new li5(parentActivity3, i4, 21, 0, false, vsbVar3);
                    li5Var4.setHeight(25);
                    return new vc9(li5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(vc9 vc9Var) {
        nc6 nc6Var;
        sc6 sc6Var;
        switch (this.Q) {
            case 2:
                super.y(vc9Var);
                h98 h98Var = (h98) this.R;
                if (h98Var.E) {
                    View view = vc9Var.a;
                    if ((view instanceof nc6) && (sc6Var = (nc6Var = (nc6) view).L) != null && sc6Var.a == h98Var.y) {
                        nc6Var.a();
                        h98Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(vc9Var);
                return;
        }
    }

    public vb(b45 b45Var, qb9 qb9Var, Activity activity, int i, int i2, ihc ihcVar, vsb vsbVar, byte b) {
        super(qb9Var, activity, i, i2, true, ihcVar, vsbVar);
        this.Q = b;
        this.R = b45Var;
    }
}
