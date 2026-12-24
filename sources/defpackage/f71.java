package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class f71 extends a52 {
    public final byte Q4;
    public final Object R4;

    public f71(Context context, e eVar, h8c h8cVar, zq1 zq1Var) {
        super(context, eVar, false, false, true, h8cVar);
        this.Q4 = (byte) 2;
        this.R4 = zq1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                g71 g71Var = (g71) obj;
                f71 f71Var = g71Var.P;
                if (f71Var != null && f71Var.isShowing()) {
                    cn.Z2(g71Var.getParentActivity(), g71.k0(g71Var));
                }
                super.d();
                return;
            case 1:
                yx1 yx1Var = (yx1) obj;
                f71 f71Var2 = yx1Var.c2;
                if (f71Var2 != null && (f71Var2.isShowing() || this.G1)) {
                    Activity parentActivity = yx1Var.getParentActivity();
                    i = ((e) yx1Var).classGuid;
                    cn.Z2(parentActivity, i);
                }
                super.d();
                yx1Var.pa(false, true);
                lw1 lw1Var = yx1Var.q1;
                if (lw1Var != null) {
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c(lw1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                zq1 zq1Var = (zq1) obj;
                if (zq1Var != null) {
                    zq1Var.run();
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
        lu1 lu1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                g71 g71Var = (g71) obj;
                f71 f71Var = g71Var.P;
                if (f71Var != null) {
                    f71Var.u(false, false);
                }
                f71 f71Var2 = g71Var.P;
                if (f71Var2 != null && f71Var2.isShowing()) {
                    cn.Z2(g71Var.getParentActivity(), g71.l0(g71Var));
                    return;
                }
                return;
            case 1:
                yx1 yx1Var = (yx1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    yx1Var.W3 = false;
                    lu1 lu1Var2 = yx1Var.e0;
                    if (lu1Var2 != null) {
                        if (!z) {
                            lu1Var2.W();
                        }
                        if (yx1Var.e0.getEditField() != null) {
                            yx1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    f71 f71Var3 = yx1Var.c2;
                    if (f71Var3 != null) {
                        f71Var3.u(false, false);
                    }
                    if (Y && (lu1Var = yx1Var.e0) != null && lu1Var.getEditField() != null) {
                        yx1Var.e0.getEditField().requestFocus();
                    }
                    f71 f71Var4 = yx1Var.c2;
                    if (f71Var4 != null && f71Var4.isShowing()) {
                        Activity parentActivity = yx1Var.getParentActivity();
                        i = ((e) yx1Var).classGuid;
                        cn.Z2(parentActivity, i);
                    }
                    yx1Var.pa(false, false);
                    lw1 lw1Var = yx1Var.q1;
                    if (lw1Var != null) {
                        WeakHashMap weakHashMap = m4d.a;
                        c4d.c(lw1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                jn8 jn8Var = (jn8) obj;
                f71 f71Var5 = jn8Var.m2;
                if (f71Var5 != null) {
                    f71Var5.u(false, false);
                }
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null && dm8Var.getEditField() != null) {
                    jn8Var.F1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public f71(e eVar, Activity activity, e eVar2, h8c h8cVar, byte b) {
        super(activity, eVar2, false, false, true, h8cVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    public f71(jn8 jn8Var, Context context, cb3 cb3Var) {
        super(context, null, false, false, true, cb3Var);
        this.Q4 = (byte) 3;
        this.R4 = jn8Var;
    }
}
