package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class ik3 implements rg9, sg9, ml4, re, z55, t18, a65, uoa, gg9 {
    public final byte a;
    public final an3 b;

    public ik3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void c() {
        an3 an3Var = this.b;
        an3Var.U = true;
        an3Var.fragmentView.invalidate();
    }

    @Override
    public final void e(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik3.e(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    public final void g(int i) {
        kl3 kl3Var = this.b.G1;
        if (kl3Var == null) {
            return;
        }
        if (i == 0) {
            kl3Var.U0(true);
        } else {
            kl3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final int k() {
        return this.b.getThemedColor(yle.X5);
    }

    @Override
    public final void l(int i) {
        this.b.K3(i);
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 5:
                an3Var.o4();
                return;
            case 6:
            case 7:
            default:
                an3Var.getMessagesController().k2();
                an3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        an3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        an3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    an3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        UndoView[] undoViewArr;
        an3 an3Var = this.b;
        an3Var.w.j(b4gVar);
        ex5 J0 = nm.J0(b4gVar, false);
        an3Var.o4 = J0.b;
        an3Var.p4 = J0.d;
        int i = b4gVar.a.f(8).d;
        if (an3Var.q4 != i) {
            an3Var.q4 = i;
            an3Var.fragmentView.requestLayout();
        }
        an3Var.J0.setPadding(0, an3Var.o4, 0, 0);
        an3Var.C5();
        for (UndoView undoView : an3Var.C0) {
            if (undoView != null) {
                int i2 = an3Var.p4 + an3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ul3 ul3Var = an3Var.K3;
        if (ul3Var != null) {
            cif.b(ul3Var, b4gVar);
        }
        return b4g.b;
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
