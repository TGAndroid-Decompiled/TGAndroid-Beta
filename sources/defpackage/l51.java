package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class l51 extends s12 {
    public final byte Q4;
    public final Object R4;

    public l51(Context context, e eVar, wue wueVar, ro1 ro1Var) {
        super(context, eVar, false, false, true, wueVar);
        this.Q4 = (byte) 2;
        this.R4 = ro1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                m51 m51Var = (m51) obj;
                l51 l51Var = m51Var.P;
                if (l51Var != null && l51Var.isShowing()) {
                    pm.a3(m51Var.getParentActivity(), m51.k0(m51Var));
                }
                super.d();
                return;
            case 1:
                wu1 wu1Var = (wu1) obj;
                l51 l51Var2 = wu1Var.c2;
                if (l51Var2 != null && (l51Var2.isShowing() || this.G1)) {
                    Activity parentActivity = wu1Var.getParentActivity();
                    i = ((e) wu1Var).classGuid;
                    pm.a3(parentActivity, i);
                }
                super.d();
                wu1Var.ta(false, true);
                st1 st1Var = wu1Var.q1;
                if (st1Var != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(st1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                ro1 ro1Var = (ro1) obj;
                if (ro1Var != null) {
                    ro1Var.run();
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
        xr1 xr1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                m51 m51Var = (m51) obj;
                l51 l51Var = m51Var.P;
                if (l51Var != null) {
                    l51Var.u(false, false);
                }
                l51 l51Var2 = m51Var.P;
                if (l51Var2 != null && l51Var2.isShowing()) {
                    pm.a3(m51Var.getParentActivity(), m51.l0(m51Var));
                    return;
                }
                return;
            case 1:
                wu1 wu1Var = (wu1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    wu1Var.W3 = false;
                    xr1 xr1Var2 = wu1Var.e0;
                    if (xr1Var2 != null) {
                        if (!z) {
                            xr1Var2.W();
                        }
                        if (wu1Var.e0.getEditField() != null) {
                            wu1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    l51 l51Var3 = wu1Var.c2;
                    if (l51Var3 != null) {
                        l51Var3.u(false, false);
                    }
                    if (Y && (xr1Var = wu1Var.e0) != null && xr1Var.getEditField() != null) {
                        wu1Var.e0.getEditField().requestFocus();
                    }
                    l51 l51Var4 = wu1Var.c2;
                    if (l51Var4 != null && l51Var4.isShowing()) {
                        Activity parentActivity = wu1Var.getParentActivity();
                        i = ((e) wu1Var).classGuid;
                        pm.a3(parentActivity, i);
                    }
                    wu1Var.ta(false, false);
                    st1 st1Var = wu1Var.q1;
                    if (st1Var != null) {
                        WeakHashMap weakHashMap = fqf.a;
                        vpf.c(st1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                xb8 xb8Var = (xb8) obj;
                l51 l51Var5 = xb8Var.m2;
                if (l51Var5 != null) {
                    l51Var5.u(false, false);
                }
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null && wa8Var.getEditField() != null) {
                    xb8Var.F1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public l51(e eVar, Activity activity, e eVar2, wue wueVar, byte b) {
        super(activity, eVar2, false, false, true, wueVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    public l51(xb8 xb8Var, Context context, j63 j63Var) {
        super(context, null, false, false, true, j63Var);
        this.Q4 = (byte) 3;
        this.R4 = xb8Var;
    }
}
