package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class e51 extends w22 {
    public final byte N4;
    public final Object O4;

    public e51(Context context, e eVar, hvb hvbVar, bp1 bp1Var) {
        super(context, eVar, false, false, true, hvbVar);
        this.N4 = (byte) 2;
        this.O4 = bp1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                f51 f51Var = (f51) obj;
                e51 e51Var = f51Var.M;
                if (e51Var != null && e51Var.isShowing()) {
                    pl.X2(f51Var.getParentActivity(), f51.d0(f51Var));
                }
                super.d();
                return;
            case 1:
                bw1 bw1Var = (bw1) obj;
                e51 e51Var2 = bw1Var.Y1;
                if (e51Var2 != null && (e51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = bw1Var.getParentActivity();
                    i = ((e) bw1Var).classGuid;
                    pl.X2(parentActivity, i);
                }
                super.d();
                bw1Var.ia(false, true);
                pu1 pu1Var = bw1Var.m1;
                if (pu1Var != null) {
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c(pu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                bp1 bp1Var = (bp1) obj;
                if (bp1Var != null) {
                    bp1Var.run();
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
                f51 f51Var = (f51) obj;
                e51 e51Var = f51Var.M;
                if (e51Var != null) {
                    e51Var.u(false, false);
                }
                e51 e51Var2 = f51Var.M;
                if (e51Var2 != null && e51Var2.isShowing()) {
                    pl.X2(f51Var.getParentActivity(), f51.e0(f51Var));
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
                    e51 e51Var3 = bw1Var.Y1;
                    if (e51Var3 != null) {
                        e51Var3.u(false, false);
                    }
                    if (Y && (ns1Var = bw1Var.a0) != null && ns1Var.getEditField() != null) {
                        bw1Var.a0.getEditField().requestFocus();
                    }
                    e51 e51Var4 = bw1Var.Y1;
                    if (e51Var4 != null && e51Var4.isShowing()) {
                        Activity parentActivity = bw1Var.getParentActivity();
                        i = ((e) bw1Var).classGuid;
                        pl.X2(parentActivity, i);
                    }
                    bw1Var.ia(false, false);
                    pu1 pu1Var = bw1Var.m1;
                    if (pu1Var != null) {
                        WeakHashMap weakHashMap = zoc.a;
                        poc.c(pu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                wc8 wc8Var = (wc8) obj;
                e51 e51Var5 = wc8Var.C2;
                if (e51Var5 != null) {
                    e51Var5.u(false, false);
                }
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null && pb8Var.getEditField() != null) {
                    wc8Var.V1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public e51(e eVar, Activity activity, e eVar2, hvb hvbVar, byte b) {
        super(activity, eVar2, false, false, true, hvbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public e51(wc8 wc8Var, Context context, w73 w73Var) {
        super(context, null, false, false, true, w73Var);
        this.N4 = (byte) 3;
        this.O4 = wc8Var;
    }
}
