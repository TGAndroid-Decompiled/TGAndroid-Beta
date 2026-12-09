package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class o51 extends f32 {
    public final byte N4;
    public final Object O4;

    public o51(Context context, e eVar, iwb iwbVar, wj1 wj1Var) {
        super(context, eVar, false, false, true, iwbVar);
        this.N4 = (byte) 2;
        this.O4 = wj1Var;
    }

    @Override
    public final void d() {
        int i;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                p51 p51Var = (p51) obj;
                o51 o51Var = p51Var.M;
                if (o51Var != null && o51Var.isShowing()) {
                    bm.Y2(p51Var.getParentActivity(), p51.d0(p51Var));
                }
                super.d();
                return;
            case 1:
                kw1 kw1Var = (kw1) obj;
                o51 o51Var2 = kw1Var.Y1;
                if (o51Var2 != null && (o51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = kw1Var.getParentActivity();
                    i = ((e) kw1Var).classGuid;
                    bm.Y2(parentActivity, i);
                }
                super.d();
                kw1Var.ia(false, true);
                yu1 yu1Var = kw1Var.m1;
                if (yu1Var != null) {
                    WeakHashMap weakHashMap = aqc.a;
                    qpc.c(yu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                wj1 wj1Var = (wj1) obj;
                if (wj1Var != null) {
                    wj1Var.run();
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
        ys1 ys1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                p51 p51Var = (p51) obj;
                o51 o51Var = p51Var.M;
                if (o51Var != null) {
                    o51Var.v(false, false);
                }
                o51 o51Var2 = p51Var.M;
                if (o51Var2 != null && o51Var2.isShowing()) {
                    bm.Y2(p51Var.getParentActivity(), p51.e0(p51Var));
                    return;
                }
                return;
            case 1:
                kw1 kw1Var = (kw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    kw1Var.S3 = false;
                    ys1 ys1Var2 = kw1Var.a0;
                    if (ys1Var2 != null) {
                        if (!z) {
                            ys1Var2.V();
                        }
                        if (kw1Var.a0.getEditField() != null) {
                            kw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    o51 o51Var3 = kw1Var.Y1;
                    if (o51Var3 != null) {
                        o51Var3.v(false, false);
                    }
                    if (Y && (ys1Var = kw1Var.a0) != null && ys1Var.getEditField() != null) {
                        kw1Var.a0.getEditField().requestFocus();
                    }
                    o51 o51Var4 = kw1Var.Y1;
                    if (o51Var4 != null && o51Var4.isShowing()) {
                        Activity parentActivity = kw1Var.getParentActivity();
                        i = ((e) kw1Var).classGuid;
                        bm.Y2(parentActivity, i);
                    }
                    kw1Var.ia(false, false);
                    yu1 yu1Var = kw1Var.m1;
                    if (yu1Var != null) {
                        WeakHashMap weakHashMap = aqc.a;
                        qpc.c(yu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                ie8 ie8Var = (ie8) obj;
                o51 o51Var5 = ie8Var.i2;
                if (o51Var5 != null) {
                    o51Var5.v(false, false);
                }
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null && bd8Var.getEditField() != null) {
                    ie8Var.B1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public o51(e eVar, Activity activity, e eVar2, iwb iwbVar, byte b) {
        super(activity, eVar2, false, false, true, iwbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public o51(ie8 ie8Var, Context context, g83 g83Var) {
        super(context, null, false, false, true, g83Var);
        this.N4 = (byte) 3;
        this.O4 = ie8Var;
    }
}
