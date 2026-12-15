package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class o51 extends b32 {
    public final byte N4;
    public final Object O4;

    public o51(Context context, e eVar, ayb aybVar, hp1 hp1Var) {
        super(context, eVar, false, false, true, aybVar);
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
                p51 p51Var = (p51) obj;
                o51 o51Var = p51Var.M;
                if (o51Var != null && o51Var.isShowing()) {
                    bm.Y2(p51Var.getParentActivity(), p51.e0(p51Var));
                }
                super.d();
                return;
            case 1:
                gw1 gw1Var = (gw1) obj;
                o51 o51Var2 = gw1Var.Y1;
                if (o51Var2 != null && (o51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = gw1Var.getParentActivity();
                    i = ((e) gw1Var).classGuid;
                    bm.Y2(parentActivity, i);
                }
                super.d();
                gw1Var.fa(false, true);
                uu1 uu1Var = gw1Var.m1;
                if (uu1Var != null) {
                    WeakHashMap weakHashMap = trc.a;
                    jrc.c(uu1Var);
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
                    bm.Y2(p51Var.getParentActivity(), p51.f0(p51Var));
                    return;
                }
                return;
            case 1:
                gw1 gw1Var = (gw1) obj;
                boolean z = this.D1;
                boolean Z = this.H1.Z();
                if (!Z) {
                    gw1Var.S3 = false;
                    ws1 ws1Var2 = gw1Var.a0;
                    if (ws1Var2 != null) {
                        if (!z) {
                            ws1Var2.V();
                        }
                        if (gw1Var.a0.getEditField() != null) {
                            gw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    o51 o51Var3 = gw1Var.Y1;
                    if (o51Var3 != null) {
                        o51Var3.v(false, false);
                    }
                    if (Z && (ws1Var = gw1Var.a0) != null && ws1Var.getEditField() != null) {
                        gw1Var.a0.getEditField().requestFocus();
                    }
                    o51 o51Var4 = gw1Var.Y1;
                    if (o51Var4 != null && o51Var4.isShowing()) {
                        Activity parentActivity = gw1Var.getParentActivity();
                        i = ((e) gw1Var).classGuid;
                        bm.Y2(parentActivity, i);
                    }
                    gw1Var.fa(false, false);
                    uu1 uu1Var = gw1Var.m1;
                    if (uu1Var != null) {
                        WeakHashMap weakHashMap = trc.a;
                        jrc.c(uu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                ff8 ff8Var = (ff8) obj;
                o51 o51Var5 = ff8Var.j2;
                if (o51Var5 != null) {
                    o51Var5.v(false, false);
                }
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null && yd8Var.getEditField() != null) {
                    ff8Var.C1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public o51(e eVar, Activity activity, e eVar2, ayb aybVar, byte b) {
        super(activity, eVar2, false, false, true, aybVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public o51(ff8 ff8Var, Context context, s83 s83Var) {
        super(context, null, false, false, true, s83Var);
        this.N4 = (byte) 3;
        this.O4 = ff8Var;
    }
}
