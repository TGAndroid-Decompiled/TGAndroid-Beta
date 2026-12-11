package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class o51 extends b32 {
    public final byte N4;
    public final Object O4;

    public o51(Context context, e eVar, ewb ewbVar, jp1 jp1Var) {
        super(context, eVar, false, false, true, ewbVar);
        this.N4 = (byte) 2;
        this.O4 = jp1Var;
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
                    am.Y2(p51Var.getParentActivity(), p51.e0(p51Var));
                }
                super.d();
                return;
            case 1:
                hw1 hw1Var = (hw1) obj;
                o51 o51Var2 = hw1Var.Y1;
                if (o51Var2 != null && (o51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = hw1Var.getParentActivity();
                    i = ((e) hw1Var).classGuid;
                    am.Y2(parentActivity, i);
                }
                super.d();
                hw1Var.ja(false, true);
                vu1 vu1Var = hw1Var.m1;
                if (vu1Var != null) {
                    WeakHashMap weakHashMap = qpc.a;
                    gpc.c(vu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                jp1 jp1Var = (jp1) obj;
                if (jp1Var != null) {
                    jp1Var.run();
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
        ws1 ws1Var;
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
                    am.Y2(p51Var.getParentActivity(), p51.f0(p51Var));
                    return;
                }
                return;
            case 1:
                hw1 hw1Var = (hw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    hw1Var.S3 = false;
                    ws1 ws1Var2 = hw1Var.a0;
                    if (ws1Var2 != null) {
                        if (!z) {
                            ws1Var2.V();
                        }
                        if (hw1Var.a0.getEditField() != null) {
                            hw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    o51 o51Var3 = hw1Var.Y1;
                    if (o51Var3 != null) {
                        o51Var3.v(false, false);
                    }
                    if (Y && (ws1Var = hw1Var.a0) != null && ws1Var.getEditField() != null) {
                        hw1Var.a0.getEditField().requestFocus();
                    }
                    o51 o51Var4 = hw1Var.Y1;
                    if (o51Var4 != null && o51Var4.isShowing()) {
                        Activity parentActivity = hw1Var.getParentActivity();
                        i = ((e) hw1Var).classGuid;
                        am.Y2(parentActivity, i);
                    }
                    hw1Var.ja(false, false);
                    vu1 vu1Var = hw1Var.m1;
                    if (vu1Var != null) {
                        WeakHashMap weakHashMap = qpc.a;
                        gpc.c(vu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                zd8 zd8Var = (zd8) obj;
                o51 o51Var5 = zd8Var.i2;
                if (o51Var5 != null) {
                    o51Var5.v(false, false);
                }
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null && sc8Var.getEditField() != null) {
                    zd8Var.B1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public o51(e eVar, Activity activity, e eVar2, ewb ewbVar, byte b) {
        super(activity, eVar2, false, false, true, ewbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public o51(zd8 zd8Var, Context context, e83 e83Var) {
        super(context, null, false, false, true, e83Var);
        this.N4 = (byte) 3;
        this.O4 = zd8Var;
    }
}
