package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class d71 extends y42 {
    public final byte Q4;
    public final Object R4;

    public d71(Context context, e eVar, z6c z6cVar, xq1 xq1Var) {
        super(context, eVar, false, false, true, z6cVar);
        this.Q4 = (byte) 2;
        this.R4 = xq1Var;
    }

    @Override
    public final void d() {
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                e71 e71Var = (e71) obj;
                d71 d71Var = e71Var.P;
                if (d71Var != null && d71Var.isShowing()) {
                    cn.Z2(e71Var.getParentActivity(), e71.k0(e71Var));
                }
                super.d();
                return;
            case 1:
                wx1 wx1Var = (wx1) obj;
                d71 d71Var2 = wx1Var.c2;
                if (d71Var2 != null && (d71Var2.isShowing() || this.G1)) {
                    cn.Z2(wx1Var.getParentActivity(), ((e) wx1Var).classGuid);
                }
                super.d();
                wx1Var.qa(false, true);
                jw1 jw1Var = wx1Var.q1;
                if (jw1Var != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    r2d.c(jw1Var);
                    return;
                }
                return;
            case 2:
                super.d();
                xq1 xq1Var = (xq1) obj;
                if (xq1Var != null) {
                    xq1Var.run();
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
        ju1 ju1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                e71 e71Var = (e71) obj;
                d71 d71Var = e71Var.P;
                if (d71Var != null) {
                    d71Var.u(false, false);
                }
                d71 d71Var2 = e71Var.P;
                if (d71Var2 != null && d71Var2.isShowing()) {
                    cn.Z2(e71Var.getParentActivity(), e71.l0(e71Var));
                    return;
                }
                return;
            case 1:
                wx1 wx1Var = (wx1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    wx1Var.W3 = false;
                    ju1 ju1Var2 = wx1Var.e0;
                    if (ju1Var2 != null) {
                        if (!z) {
                            ju1Var2.W();
                        }
                        if (wx1Var.e0.getEditField() != null) {
                            wx1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    d71 d71Var3 = wx1Var.c2;
                    if (d71Var3 != null) {
                        d71Var3.u(false, false);
                    }
                    if (Y && (ju1Var = wx1Var.e0) != null && ju1Var.getEditField() != null) {
                        wx1Var.e0.getEditField().requestFocus();
                    }
                    d71 d71Var4 = wx1Var.c2;
                    if (d71Var4 != null && d71Var4.isShowing()) {
                        cn.Z2(wx1Var.getParentActivity(), ((e) wx1Var).classGuid);
                    }
                    wx1Var.qa(false, false);
                    jw1 jw1Var = wx1Var.q1;
                    if (jw1Var != null) {
                        WeakHashMap weakHashMap = b3d.a;
                        r2d.c(jw1Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                jm8 jm8Var = (jm8) obj;
                d71 d71Var5 = jm8Var.m2;
                if (d71Var5 != null) {
                    d71Var5.u(false, false);
                }
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null && dl8Var.getEditField() != null) {
                    jm8Var.F1.getEditField().requestFocus();
                    return;
                }
                return;
        }
    }

    public d71(e eVar, Activity activity, e eVar2, z6c z6cVar, byte b) {
        super(activity, eVar2, false, false, true, z6cVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    public d71(jm8 jm8Var, Context context, ab3 ab3Var) {
        super(context, null, false, false, true, ab3Var);
        this.Q4 = (byte) 3;
        this.R4 = jm8Var;
    }
}
