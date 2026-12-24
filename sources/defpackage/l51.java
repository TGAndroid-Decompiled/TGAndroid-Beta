package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class l51 extends u22 {
    public final byte N4;
    public final Object O4;

    public l51(Context context, e eVar, k0c k0cVar, ep1 ep1Var) {
        super(context, eVar, false, false, true, k0cVar);
        this.N4 = (byte) 2;
        this.O4 = ep1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                m51 m51Var = (m51) obj;
                l51 l51Var = m51Var.M;
                if (l51Var != null && l51Var.isShowing()) {
                    bm.Z2(m51Var.getParentActivity(), m51.d0(m51Var));
                }
                super.d();
                return;
            case 1:
                zv1 zv1Var = (zv1) obj;
                l51 l51Var2 = zv1Var.Z1;
                if (l51Var2 != null && (l51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = zv1Var.getParentActivity();
                    i = ((e) zv1Var).classGuid;
                    bm.Z2(parentActivity, i);
                }
                super.d();
                zv1Var.ha(false, true);
                nu1 nu1Var = zv1Var.n1;
                if (nu1Var != null) {
                    WeakHashMap weakHashMap = cvc.a;
                    suc.c(nu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                ep1 ep1Var = (ep1) obj;
                if (ep1Var != null) {
                    ep1Var.run();
                    return;
                }
                return;
            default:
                super.d();
                return;
        }
    }

    @Override
    public final void p() {
        int i;
        ps1 ps1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                m51 m51Var = (m51) obj;
                l51 l51Var = m51Var.M;
                if (l51Var != null) {
                    l51Var.u(false, false);
                }
                l51 l51Var2 = m51Var.M;
                if (l51Var2 != null && l51Var2.isShowing()) {
                    bm.Z2(m51Var.getParentActivity(), m51.e0(m51Var));
                    return;
                }
                return;
            case 1:
                zv1 zv1Var = (zv1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    zv1Var.T3 = false;
                    ps1 ps1Var2 = zv1Var.b0;
                    if (ps1Var2 != null) {
                        if (!z) {
                            ps1Var2.V();
                        }
                        if (zv1Var.b0.getEditField() != null) {
                            zv1Var.b0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    l51 l51Var3 = zv1Var.Z1;
                    if (l51Var3 != null) {
                        l51Var3.u(false, false);
                    }
                    if (Y && (ps1Var = zv1Var.b0) != null && ps1Var.getEditField() != null) {
                        zv1Var.b0.getEditField().requestFocus();
                    }
                    l51 l51Var4 = zv1Var.Z1;
                    if (l51Var4 != null && l51Var4.isShowing()) {
                        Activity parentActivity = zv1Var.getParentActivity();
                        i = ((e) zv1Var).classGuid;
                        bm.Z2(parentActivity, i);
                    }
                    zv1Var.ha(false, false);
                    nu1 nu1Var = zv1Var.n1;
                    if (nu1Var != null) {
                        WeakHashMap weakHashMap = cvc.a;
                        suc.c(nu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                vg8 vg8Var = (vg8) obj;
                l51 l51Var5 = vg8Var.j2;
                if (l51Var5 != null) {
                    l51Var5.u(false, false);
                }
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null && pf8Var.getEditField() != null) {
                    vg8Var.C1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public l51(e eVar, Activity activity, e eVar2, k0c k0cVar, byte b) {
        super(activity, eVar2, false, false, true, k0cVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public l51(vg8 vg8Var, Context context, n83 n83Var) {
        super(context, null, false, false, true, n83Var);
        this.N4 = (byte) 3;
        this.O4 = vg8Var;
    }
}
