package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class vb extends ccc {
    public final byte Q;
    public final Object R;

    public vb(KeyEvent.Callback callback, l99 l99Var, Context context, int i, zec zecVar, kqb kqbVar, byte b) {
        super(l99Var, context, i, 0, false, zecVar, kqbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        la6 la6Var;
        qa6 qa6Var;
        switch (this.Q) {
            case 2:
                super.t(na9Var, i);
                a78 a78Var = (a78) this.R;
                if (a78Var.E) {
                    View view = na9Var.a;
                    if ((view instanceof la6) && (qa6Var = (la6Var = (la6) view).L) != null && qa6Var.a == a78Var.y) {
                        la6Var.a();
                        a78Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(na9Var, i);
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i == 42) {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = pqb.L6;
                    kqbVar = ((e) bcVar).resourceProvider;
                    kg5 kg5Var = new kg5(parentActivity, i2, 21, 0, false, kqbVar);
                    kg5Var.setHeight(25);
                    return new na9(kg5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                pg1 pg1Var = (pg1) obj;
                if (i == 42) {
                    kg5 kg5Var2 = new kg5(pg1Var.getParentActivity(), pqb.L6, 21, 0, false, pg1.B0(pg1Var));
                    kg5Var2.setHeight(25);
                    return new na9(kg5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                wf9 wf9Var = (wf9) obj;
                if (i == 0) {
                    return new na9(new kg5(wf9Var.getContext(), pqb.L6, 13, 12, 4, false, false, wf9Var.J0));
                }
                if (i == 42) {
                    return new na9(new kg5(wf9Var.getContext(), pqb.L6, 13, 12, 4, false, true, wf9Var.J0));
                }
                return super.x(viewGroup, i);
            case 4:
                b2b b2bVar = (b2b) obj;
                if (i == 42) {
                    Activity parentActivity2 = b2bVar.getParentActivity();
                    int i3 = pqb.L6;
                    kqbVar2 = ((e) b2bVar).resourceProvider;
                    kg5 kg5Var3 = new kg5(parentActivity2, i3, 21, 0, false, kqbVar2);
                    kg5Var3.setHeight(25);
                    return new na9(kg5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                ikb ikbVar = (ikb) obj;
                if (i == 42) {
                    Activity parentActivity3 = ikbVar.getParentActivity();
                    int i4 = pqb.L6;
                    kqbVar3 = ((e) ikbVar).resourceProvider;
                    kg5 kg5Var4 = new kg5(parentActivity3, i4, 21, 0, false, kqbVar3);
                    kg5Var4.setHeight(25);
                    return new na9(kg5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(na9 na9Var) {
        la6 la6Var;
        qa6 qa6Var;
        switch (this.Q) {
            case 2:
                super.y(na9Var);
                a78 a78Var = (a78) this.R;
                if (a78Var.E) {
                    View view = na9Var.a;
                    if ((view instanceof la6) && (qa6Var = (la6Var = (la6) view).L) != null && qa6Var.a == a78Var.y) {
                        la6Var.a();
                        a78Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(na9Var);
                return;
        }
    }

    public vb(j25 j25Var, l99 l99Var, Activity activity, int i, int i2, zec zecVar, kqb kqbVar, byte b) {
        super(l99Var, activity, i, i2, true, zecVar, kqbVar);
        this.Q = b;
        this.R = j25Var;
    }
}
