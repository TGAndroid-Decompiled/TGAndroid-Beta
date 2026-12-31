package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class ri3 implements gb9, hb9, zi4, te, f35, lx7, g35, iia, va9 {
    public final byte a;
    public final jl3 b;

    public ri3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        UndoView[] undoViewArr;
        jl3 jl3Var = this.b;
        jl3Var.w.j(qbgVar);
        ut5 J0 = pm.J0(qbgVar, false);
        jl3Var.o4 = J0.b;
        jl3Var.p4 = J0.d;
        int i = qbgVar.a.f(8).d;
        if (jl3Var.q4 != i) {
            jl3Var.q4 = i;
            jl3Var.fragmentView.requestLayout();
        }
        jl3Var.J0.setPadding(0, jl3Var.o4, 0, 0);
        jl3Var.E5();
        for (UndoView undoView : jl3Var.C0) {
            if (undoView != null) {
                int i2 = jl3Var.p4 + jl3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null) {
            fqf.b(ek3Var, qbgVar);
        }
        return qbg.b;
    }

    @Override
    public final void b() {
        jl3 jl3Var = this.b;
        jl3Var.U = true;
        jl3Var.fragmentView.invalidate();
    }

    @Override
    public final void e(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri3.e(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    public final void g(int i) {
        uj3 uj3Var = this.b.G1;
        if (uj3Var == null) {
            return;
        }
        if (i == 0) {
            uj3Var.V0(true);
        } else {
            uj3Var.t2(true, false);
        }
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(ave.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.D5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 5:
                jl3Var.o4();
                return;
            case 6:
            case 7:
            default:
                jl3Var.getMessagesController().k2();
                jl3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        jl3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        jl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    jl3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
