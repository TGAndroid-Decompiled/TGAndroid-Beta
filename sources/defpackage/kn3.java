package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class kn3 implements jn9, kn9, kp4, we, ea5, a78, fa5, rwa, ym9 {
    public final byte a;
    public final eq3 b;

    public kn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override
    public final void e() {
        eq3 eq3Var = this.b;
        eq3Var.U = true;
        eq3Var.fragmentView.invalidate();
    }

    @Override
    public final void f(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn3.f(float, float, int, android.view.View):void");
    }

    public final void g(int i) {
        mo3 mo3Var = this.b.G1;
        if (mo3Var == null) {
            return;
        }
        if (i == 0) {
            mo3Var.U0(true);
        } else {
            mo3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final int i() {
        return this.b.getThemedColor(d7c.X5);
    }

    @Override
    public final void l(int i) {
        this.b.K3(i);
    }

    @Override
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 5:
                eq3Var.o4();
                return;
            case 6:
            case 7:
            default:
                eq3Var.getMessagesController().k2();
                eq3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        eq3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        eq3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    eq3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        UndoView[] undoViewArr;
        eq3 eq3Var = this.b;
        eq3Var.w.j(ipdVar);
        x26 J0 = cn.J0(ipdVar, false);
        eq3Var.o4 = J0.b;
        eq3Var.p4 = J0.d;
        int i = ipdVar.a.f(8).d;
        if (eq3Var.q4 != i) {
            eq3Var.q4 = i;
            eq3Var.fragmentView.requestLayout();
        }
        eq3Var.J0.setPadding(0, eq3Var.o4, 0, 0);
        eq3Var.C5();
        for (UndoView undoView : eq3Var.C0) {
            if (undoView != null) {
                int i2 = eq3Var.p4 + eq3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        wo3 wo3Var = eq3Var.K3;
        if (wo3Var != null) {
            b3d.b(wo3Var, ipdVar);
        }
        return ipd.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
