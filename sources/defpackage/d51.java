package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class d51 extends w22 {
    public final byte N4;
    public final Object O4;

    public d51(Context context, e eVar, rtb rtbVar, ap1 ap1Var) {
        super(context, eVar, false, false, true, rtbVar);
        this.N4 = (byte) 2;
        this.O4 = ap1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                e51 e51Var = (e51) obj;
                d51 d51Var = e51Var.M;
                if (d51Var != null && d51Var.isShowing()) {
                    ol.W2(e51Var.getParentActivity(), e51.d0(e51Var));
                }
                super.d();
                return;
            case 1:
                bw1 bw1Var = (bw1) obj;
                d51 d51Var2 = bw1Var.Y1;
                if (d51Var2 != null && (d51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = bw1Var.getParentActivity();
                    i = ((e) bw1Var).classGuid;
                    ol.W2(parentActivity, i);
                }
                super.d();
                bw1Var.ia(false, true);
                pu1 pu1Var = bw1Var.m1;
                if (pu1Var != null) {
                    WeakHashMap weakHashMap = jnc.a;
                    zmc.c(pu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                ap1 ap1Var = (ap1) obj;
                if (ap1Var != null) {
                    ap1Var.run();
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
        ns1 ns1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                e51 e51Var = (e51) obj;
                d51 d51Var = e51Var.M;
                if (d51Var != null) {
                    d51Var.u(false, false);
                }
                d51 d51Var2 = e51Var.M;
                if (d51Var2 != null && d51Var2.isShowing()) {
                    ol.W2(e51Var.getParentActivity(), e51.e0(e51Var));
                    return;
                }
                return;
            case 1:
                bw1 bw1Var = (bw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    bw1Var.S3 = false;
                    ns1 ns1Var2 = bw1Var.a0;
                    if (ns1Var2 != null) {
                        if (!z) {
                            ns1Var2.V();
                        }
                        if (bw1Var.a0.getEditField() != null) {
                            bw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    d51 d51Var3 = bw1Var.Y1;
                    if (d51Var3 != null) {
                        d51Var3.u(false, false);
                    }
                    if (Y && (ns1Var = bw1Var.a0) != null && ns1Var.getEditField() != null) {
                        bw1Var.a0.getEditField().requestFocus();
                    }
                    d51 d51Var4 = bw1Var.Y1;
                    if (d51Var4 != null && d51Var4.isShowing()) {
                        Activity parentActivity = bw1Var.getParentActivity();
                        i = ((e) bw1Var).classGuid;
                        ol.W2(parentActivity, i);
                    }
                    bw1Var.ia(false, false);
                    pu1 pu1Var = bw1Var.m1;
                    if (pu1Var != null) {
                        WeakHashMap weakHashMap = jnc.a;
                        zmc.c(pu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                nb8 nb8Var = (nb8) obj;
                d51 d51Var5 = nb8Var.C2;
                if (d51Var5 != null) {
                    d51Var5.u(false, false);
                }
                fa8 fa8Var = nb8Var.V1;
                if (fa8Var != null && fa8Var.getEditField() != null) {
                    nb8Var.V1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public d51(e eVar, Activity activity, e eVar2, rtb rtbVar, byte b) {
        super(activity, eVar2, false, false, true, rtbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public d51(nb8 nb8Var, Context context, w73 w73Var) {
        super(context, null, false, false, true, w73Var);
        this.N4 = (byte) 3;
        this.O4 = nb8Var;
    }
}
