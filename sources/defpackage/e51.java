package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class e51 extends x22 {
    public final byte N4;
    public final Object O4;

    public e51(Context context, e eVar, stb stbVar, cp1 cp1Var) {
        super(context, eVar, false, false, true, stbVar);
        this.N4 = (byte) 2;
        this.O4 = cp1Var;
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
                cw1 cw1Var = (cw1) obj;
                e51 e51Var2 = cw1Var.Y1;
                if (e51Var2 != null && (e51Var2.isShowing() || this.D1)) {
                    Activity parentActivity = cw1Var.getParentActivity();
                    i = ((e) cw1Var).classGuid;
                    pl.X2(parentActivity, i);
                }
                super.d();
                cw1Var.ia(false, true);
                qu1 qu1Var = cw1Var.m1;
                if (qu1Var != null) {
                    WeakHashMap weakHashMap = knc.a;
                    anc.c(qu1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                cp1 cp1Var = (cp1) obj;
                if (cp1Var != null) {
                    cp1Var.run();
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
        os1 os1Var;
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
                cw1 cw1Var = (cw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    cw1Var.S3 = false;
                    os1 os1Var2 = cw1Var.a0;
                    if (os1Var2 != null) {
                        if (!z) {
                            os1Var2.V();
                        }
                        if (cw1Var.a0.getEditField() != null) {
                            cw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    e51 e51Var3 = cw1Var.Y1;
                    if (e51Var3 != null) {
                        e51Var3.u(false, false);
                    }
                    if (Y && (os1Var = cw1Var.a0) != null && os1Var.getEditField() != null) {
                        cw1Var.a0.getEditField().requestFocus();
                    }
                    e51 e51Var4 = cw1Var.Y1;
                    if (e51Var4 != null && e51Var4.isShowing()) {
                        Activity parentActivity = cw1Var.getParentActivity();
                        i = ((e) cw1Var).classGuid;
                        pl.X2(parentActivity, i);
                    }
                    cw1Var.ia(false, false);
                    qu1 qu1Var = cw1Var.m1;
                    if (qu1Var != null) {
                        WeakHashMap weakHashMap = knc.a;
                        anc.c(qu1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                ob8 ob8Var = (ob8) obj;
                e51 e51Var5 = ob8Var.C2;
                if (e51Var5 != null) {
                    e51Var5.u(false, false);
                }
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null && ga8Var.getEditField() != null) {
                    ob8Var.V1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public e51(e eVar, Activity activity, e eVar2, stb stbVar, byte b) {
        super(activity, eVar2, false, false, true, stbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    public e51(ob8 ob8Var, Context context, x73 x73Var) {
        super(context, null, false, false, true, x73Var);
        this.N4 = (byte) 3;
        this.O4 = ob8Var;
    }
}
