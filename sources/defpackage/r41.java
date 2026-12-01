package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class r41 extends j22 {
    public final byte N4;
    public final Object O4;

    public r41(Context context, e eVar, vsb vsbVar, no1 no1Var) {
        super(context, eVar, false, false, true, vsbVar);
        this.N4 = (byte) 2;
        this.O4 = no1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                s41 s41Var = (s41) obj;
                r41 r41Var = s41Var.M;
                if (r41Var != null && r41Var.isShowing()) {
                    gl.W2(s41Var.getParentActivity(), s41.c0(s41Var));
                }
                super.d();
                return;
            case 1:
                ov1 ov1Var = (ov1) obj;
                r41 r41Var2 = ov1Var.Y1;
                if (r41Var2 != null && (r41Var2.isShowing() || this.D1)) {
                    Activity parentActivity = ov1Var.getParentActivity();
                    i = ((e) ov1Var).classGuid;
                    gl.W2(parentActivity, i);
                }
                super.d();
                ov1Var.ha(false, true);
                cu1 cu1Var = ov1Var.m1;
                if (cu1Var != null) {
                    WeakHashMap weakHashMap = imc.a;
                    ylc.c(cu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                no1 no1Var = (no1) obj;
                if (no1Var != null) {
                    no1Var.run();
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
        as1 as1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                s41 s41Var = (s41) obj;
                r41 r41Var = s41Var.M;
                if (r41Var != null) {
                    r41Var.u(false, false);
                }
                r41 r41Var2 = s41Var.M;
                if (r41Var2 != null && r41Var2.isShowing()) {
                    gl.W2(s41Var.getParentActivity(), s41.d0(s41Var));
                    return;
                }
                return;
            case 1:
                ov1 ov1Var = (ov1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    ov1Var.S3 = false;
                    as1 as1Var2 = ov1Var.a0;
                    if (as1Var2 != null) {
                        if (!z) {
                            as1Var2.V();
                        }
                        if (ov1Var.a0.getEditField() != null) {
                            ov1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    r41 r41Var3 = ov1Var.Y1;
                    if (r41Var3 != null) {
                        r41Var3.u(false, false);
                    }
                    if (Y && (as1Var = ov1Var.a0) != null && as1Var.getEditField() != null) {
                        ov1Var.a0.getEditField().requestFocus();
                    }
                    r41 r41Var4 = ov1Var.Y1;
                    if (r41Var4 != null && r41Var4.isShowing()) {
                        Activity parentActivity = ov1Var.getParentActivity();
                        i = ((e) ov1Var).classGuid;
                        gl.W2(parentActivity, i);
                    }
                    ov1Var.ha(false, false);
                    cu1 cu1Var = ov1Var.m1;
                    if (cu1Var != null) {
                        WeakHashMap weakHashMap = imc.a;
                        ylc.c(cu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                ua8 ua8Var = (ua8) obj;
                r41 r41Var5 = ua8Var.y2;
                if (r41Var5 != null) {
                    r41Var5.u(false, false);
                }
                m98 m98Var = ua8Var.R1;
                if (m98Var != null && m98Var.getEditField() != null) {
                    ua8Var.R1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public r41(e eVar, Activity activity, e eVar2, vsb vsbVar, byte b) {
        super(activity, eVar2, false, false, true, vsbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public r41(ua8 ua8Var, Context context, d73 d73Var) {
        super(context, null, false, false, true, d73Var);
        this.N4 = (byte) 3;
        this.O4 = ua8Var;
    }
}
