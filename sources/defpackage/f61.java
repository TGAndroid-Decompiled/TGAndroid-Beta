package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class f61 extends d42 {
    public final byte Q4;
    public final Object R4;

    public f61(Context context, e eVar, f6c f6cVar, fq1 fq1Var) {
        super(context, eVar, false, false, true, f6cVar);
        this.Q4 = (byte) 2;
        this.R4 = fq1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                g61 g61Var = (g61) obj;
                f61 f61Var = g61Var.P;
                if (f61Var != null && f61Var.isShowing()) {
                    cm.Y2(g61Var.getParentActivity(), g61.k0(g61Var));
                }
                super.d();
                return;
            case 1:
                zw1 zw1Var = (zw1) obj;
                f61 f61Var2 = zw1Var.b2;
                if (f61Var2 != null && (f61Var2.isShowing() || this.G1)) {
                    Activity parentActivity = zw1Var.getParentActivity();
                    i = ((e) zw1Var).classGuid;
                    cm.Y2(parentActivity, i);
                }
                super.d();
                zw1Var.ma(false, true);
                nv1 nv1Var = zw1Var.p1;
                if (nv1Var != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c(nv1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                fq1 fq1Var = (fq1) obj;
                if (fq1Var != null) {
                    fq1Var.run();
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
        ot1 ot1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                g61 g61Var = (g61) obj;
                f61 f61Var = g61Var.P;
                if (f61Var != null) {
                    f61Var.u(false, false);
                }
                f61 f61Var2 = g61Var.P;
                if (f61Var2 != null && f61Var2.isShowing()) {
                    cm.Y2(g61Var.getParentActivity(), g61.l0(g61Var));
                    return;
                }
                return;
            case 1:
                zw1 zw1Var = (zw1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    zw1Var.V3 = false;
                    ot1 ot1Var2 = zw1Var.d0;
                    if (ot1Var2 != null) {
                        if (!z) {
                            ot1Var2.V();
                        }
                        if (zw1Var.d0.getEditField() != null) {
                            zw1Var.d0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    f61 f61Var3 = zw1Var.b2;
                    if (f61Var3 != null) {
                        f61Var3.u(false, false);
                    }
                    if (Y && (ot1Var = zw1Var.d0) != null && ot1Var.getEditField() != null) {
                        zw1Var.d0.getEditField().requestFocus();
                    }
                    f61 f61Var4 = zw1Var.b2;
                    if (f61Var4 != null && f61Var4.isShowing()) {
                        Activity parentActivity = zw1Var.getParentActivity();
                        i = ((e) zw1Var).classGuid;
                        cm.Y2(parentActivity, i);
                    }
                    zw1Var.ma(false, false);
                    nv1 nv1Var = zw1Var.p1;
                    if (nv1Var != null) {
                        WeakHashMap weakHashMap = c2d.a;
                        s1d.c(nv1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                xl8 xl8Var = (xl8) obj;
                f61 f61Var5 = xl8Var.m2;
                if (f61Var5 != null) {
                    f61Var5.u(false, false);
                }
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null && rk8Var.getEditField() != null) {
                    xl8Var.F1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public f61(e eVar, Activity activity, e eVar2, f6c f6cVar, byte b) {
        super(activity, eVar2, false, false, true, f6cVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    public f61(xl8 xl8Var, Context context, y93 y93Var) {
        super(context, null, false, false, true, y93Var);
        this.Q4 = (byte) 3;
        this.R4 = xl8Var;
    }
}
