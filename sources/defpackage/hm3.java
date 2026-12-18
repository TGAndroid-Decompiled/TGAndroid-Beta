package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class hm3 implements qm9, rm9, fo4, wd, x85, i68, y85, bwa, em9 {
    public final byte a;
    public final bp3 b;

    public hm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        UndoView[] undoViewArr;
        bp3 bp3Var = this.b;
        bp3Var.w.j(codVar);
        u16 I0 = cm.I0(codVar, false);
        bp3Var.o4 = I0.b;
        bp3Var.p4 = I0.d;
        int i = codVar.a.f(8).d;
        if (bp3Var.q4 != i) {
            bp3Var.q4 = i;
            bp3Var.fragmentView.requestLayout();
        }
        bp3Var.J0.setPadding(0, bp3Var.o4, 0, 0);
        bp3Var.D5();
        for (UndoView undoView : bp3Var.C0) {
            if (undoView != null) {
                int i2 = bp3Var.p4 + bp3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null) {
            c2d.b(tn3Var, codVar);
        }
        return cod.b;
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override
    public final void e() {
        bp3 bp3Var = this.b;
        bp3Var.U = true;
        bp3Var.fragmentView.invalidate();
    }

    @Override
    public final void f(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm3.f(float, float, int, android.view.View):void");
    }

    public final void g(int i) {
        jn3 jn3Var = this.b.G1;
        if (jn3Var == null) {
            return;
        }
        if (i == 0) {
            jn3Var.T0(true);
        } else {
            jn3Var.o2(true, false);
        }
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(j6c.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.C5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 5:
                bp3Var.o4();
                return;
            case 6:
            case 7:
            default:
                bp3Var.getMessagesController().g2();
                bp3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        bp3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bp3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    bp3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
