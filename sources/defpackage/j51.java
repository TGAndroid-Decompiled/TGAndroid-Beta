package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class j51 extends b32 {
    public final byte N4;
    public final Object O4;

    public j51(Context context, e eVar, nvb nvbVar, hp1 hp1Var) {
        super(context, eVar, false, false, true, nvbVar);
        this.N4 = (byte) 2;
        this.O4 = hp1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                k51 k51Var = (k51) obj;
                j51 j51Var = k51Var.M;
                if (j51Var != null && j51Var.isShowing()) {
                    ul.X2(k51Var.getParentActivity(), k51.d0(k51Var));
                }
                super.d();
                return;
            case 1:
                gw1 gw1Var = (gw1) obj;
                j51 j51Var2 = gw1Var.Y1;
                if (j51Var2 != null && (j51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = gw1Var.getParentActivity();
                    i = ((e) gw1Var).classGuid;
                    ul.X2(parentActivity, i);
                }
                super.d();
                gw1Var.ia(false, true);
                uu1 uu1Var = gw1Var.m1;
                if (uu1Var != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(uu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                hp1 hp1Var = (hp1) obj;
                if (hp1Var != null) {
                    hp1Var.run();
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
        ts1 ts1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                k51 k51Var = (k51) obj;
                j51 j51Var = k51Var.M;
                if (j51Var != null) {
                    j51Var.v(false, false);
                }
                j51 j51Var2 = k51Var.M;
                if (j51Var2 != null && j51Var2.isShowing()) {
                    ul.X2(k51Var.getParentActivity(), k51.e0(k51Var));
                    return;
                }
                return;
            case 1:
                gw1 gw1Var = (gw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    gw1Var.S3 = false;
                    ts1 ts1Var2 = gw1Var.a0;
                    if (ts1Var2 != null) {
                        if (!z) {
                            ts1Var2.V();
                        }
                        if (gw1Var.a0.getEditField() != null) {
                            gw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    j51 j51Var3 = gw1Var.Y1;
                    if (j51Var3 != null) {
                        j51Var3.v(false, false);
                    }
                    if (Y && (ts1Var = gw1Var.a0) != null && ts1Var.getEditField() != null) {
                        gw1Var.a0.getEditField().requestFocus();
                    }
                    j51 j51Var4 = gw1Var.Y1;
                    if (j51Var4 != null && j51Var4.isShowing()) {
                        Activity parentActivity = gw1Var.getParentActivity();
                        i = ((e) gw1Var).classGuid;
                        ul.X2(parentActivity, i);
                    }
                    gw1Var.ia(false, false);
                    uu1 uu1Var = gw1Var.m1;
                    if (uu1Var != null) {
                        WeakHashMap weakHashMap = gpc.a;
                        woc.c(uu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                dd8 dd8Var = (dd8) obj;
                j51 j51Var5 = dd8Var.i2;
                if (j51Var5 != null) {
                    j51Var5.v(false, false);
                }
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null && wb8Var.getEditField() != null) {
                    dd8Var.B1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public j51(e eVar, Activity activity, e eVar2, nvb nvbVar, byte b) {
        super(activity, eVar2, false, false, true, nvbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public j51(dd8 dd8Var, Context context, b83 b83Var) {
        super(context, null, false, false, true, b83Var);
        this.N4 = (byte) 3;
        this.O4 = dd8Var;
    }
}
