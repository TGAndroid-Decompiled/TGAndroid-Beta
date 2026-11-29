package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class f51 extends o22 {
    public final byte H4;
    public final Object I4;

    public f51(Context context, e eVar, wqb wqbVar, zo1 zo1Var) {
        super(context, eVar, false, false, true, wqbVar);
        this.H4 = (byte) 2;
        this.I4 = zo1Var;
    }

    @Override
    public final void H() {
        int i;
        byte b = this.H4;
        Object obj = this.I4;
        switch (b) {
            case 0:
                g51 g51Var = (g51) obj;
                f51 f51Var = g51Var.M;
                if (f51Var != null && f51Var.isShowing()) {
                    hm.V2(g51Var.getParentActivity(), g51.d0(g51Var));
                }
                super.H();
                return;
            case 1:
                zv1 zv1Var = (zv1) obj;
                f51 f51Var2 = zv1Var.Y1;
                if (f51Var2 != null && (f51Var2.isShowing() || this.r2)) {
                    Activity parentActivity = zv1Var.getParentActivity();
                    i = ((e) zv1Var).classGuid;
                    hm.V2(parentActivity, i);
                }
                super.H();
                zv1Var.ja(false, true);
                nu1 nu1Var = zv1Var.m1;
                if (nu1Var != null) {
                    WeakHashMap weakHashMap = lkc.a;
                    bkc.c(nu1Var);
                    return;
                }
                return;
            case 2:
                super.H();
                zo1 zo1Var = (zo1) obj;
                if (zo1Var != null) {
                    zo1Var.run();
                    return;
                }
                return;
            default:
                super.H();
                return;
        }
    }

    @Override
    public final void l0() {
        int i;
        ns1 ns1Var;
        byte b = this.H4;
        Object obj = this.I4;
        switch (b) {
            case 0:
                g51 g51Var = (g51) obj;
                f51 f51Var = g51Var.M;
                if (f51Var != null) {
                    f51Var.w0(false);
                }
                f51 f51Var2 = g51Var.M;
                if (f51Var2 != null && f51Var2.isShowing()) {
                    hm.V2(g51Var.getParentActivity(), g51.e0(g51Var));
                    return;
                }
                return;
            case 1:
                zv1 zv1Var = (zv1) obj;
                boolean z = this.r2;
                boolean N = this.v2.N();
                if (!N) {
                    zv1Var.S3 = false;
                    ns1 ns1Var2 = zv1Var.a0;
                    if (ns1Var2 != null) {
                        if (!z) {
                            ns1Var2.U();
                        }
                        if (zv1Var.a0.getEditField() != null) {
                            zv1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    f51 f51Var3 = zv1Var.Y1;
                    if (f51Var3 != null) {
                        f51Var3.w0(false);
                    }
                    if (N && (ns1Var = zv1Var.a0) != null && ns1Var.getEditField() != null) {
                        zv1Var.a0.getEditField().requestFocus();
                    }
                    f51 f51Var4 = zv1Var.Y1;
                    if (f51Var4 != null && f51Var4.isShowing()) {
                        Activity parentActivity = zv1Var.getParentActivity();
                        i = ((e) zv1Var).classGuid;
                        hm.V2(parentActivity, i);
                    }
                    zv1Var.ja(false, false);
                    nu1 nu1Var = zv1Var.m1;
                    if (nu1Var != null) {
                        WeakHashMap weakHashMap = lkc.a;
                        bkc.c(nu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                x88 x88Var = (x88) obj;
                f51 f51Var5 = x88Var.y2;
                if (f51Var5 != null) {
                    f51Var5.w0(false);
                }
                p78 p78Var = x88Var.R1;
                if (p78Var != null && p78Var.getEditField() != null) {
                    x88Var.R1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public f51(e eVar, Activity activity, e eVar2, wqb wqbVar, byte b) {
        super(activity, eVar2, false, false, true, wqbVar);
        this.H4 = b;
        this.I4 = eVar;
    }

    public f51(x88 x88Var, Context context, f73 f73Var) {
        super(context, null, false, false, true, f73Var);
        this.H4 = (byte) 3;
        this.I4 = x88Var;
    }
}
