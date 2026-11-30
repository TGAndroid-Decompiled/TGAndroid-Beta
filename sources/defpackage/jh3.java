package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class jh3 implements ga9, ha9, rh4, fd, j05, qu7, k05, kia, v99 {
    public final byte a;
    public final gk3 b;

    public jh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        UndoView[] undoViewArr;
        gk3 gk3Var = this.b;
        gk3Var.w.j(a7dVar);
        os5 I0 = hl.I0(a7dVar, false);
        gk3Var.l4 = I0.b;
        gk3Var.m4 = I0.d;
        int i = a7dVar.a.f(8).d;
        if (gk3Var.n4 != i) {
            gk3Var.n4 = i;
            gk3Var.fragmentView.requestLayout();
        }
        gk3Var.G0.setPadding(0, gk3Var.l4, 0, 0);
        gk3Var.t5();
        for (UndoView undoView : gk3Var.z0) {
            if (undoView != null) {
                int i2 = gk3Var.m4 + gk3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null) {
            hlc.b(xi3Var, a7dVar);
        }
        return a7d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.M3(i);
        return false;
    }

    @Override
    public final void e() {
        gk3 gk3Var = this.b;
        gk3Var.R = true;
        gk3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        ni3 ni3Var = this.b.D1;
        if (ni3Var == null) {
            return;
        }
        if (i == 0) {
            ni3Var.R0(true);
        } else {
            ni3Var.n2(true, false);
        }
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(xrb.d6);
    }

    @Override
    public final void h(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh3.h(float, float, int, android.view.View):void");
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.s5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void j(int i) {
        this.b.C3(i);
    }

    @Override
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 5:
                gk3Var.f4();
                return;
            case 6:
            case 7:
            default:
                gk3Var.getMessagesController().g2();
                gk3Var.z3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        gk3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        gk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    gk3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
