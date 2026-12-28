package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class hk3 implements ze9, af9, ll4, re, y55, c08, z55, zma, oe9 {
    public final byte a;
    public final zm3 b;

    public hk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void c() {
        zm3 zm3Var = this.b;
        zm3Var.U = true;
        zm3Var.fragmentView.invalidate();
    }

    @Override
    public final void e(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk3.e(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    public final void g(int i) {
        jl3 jl3Var = this.b.G1;
        if (jl3Var == null) {
            return;
        }
        if (i == 0) {
            jl3Var.U0(true);
        } else {
            jl3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final int k() {
        return this.b.getThemedColor(aje.X5);
    }

    @Override
    public final void q(int i) {
        this.b.K3(i);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        UndoView[] undoViewArr;
        zm3 zm3Var = this.b;
        zm3Var.w.j(g0gVar);
        dx5 J0 = nm.J0(g0gVar, false);
        zm3Var.o4 = J0.b;
        zm3Var.p4 = J0.d;
        int i = g0gVar.a.f(8).d;
        if (zm3Var.q4 != i) {
            zm3Var.q4 = i;
            zm3Var.fragmentView.requestLayout();
        }
        zm3Var.J0.setPadding(0, zm3Var.o4, 0, 0);
        zm3Var.C5();
        for (UndoView undoView : zm3Var.C0) {
            if (undoView != null) {
                int i2 = zm3Var.p4 + zm3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        tl3 tl3Var = zm3Var.K3;
        if (tl3Var != null) {
            fef.b(tl3Var, g0gVar);
        }
        return g0g.b;
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 5:
                zm3Var.o4();
                return;
            case 6:
            case 7:
            default:
                zm3Var.getMessagesController().k2();
                zm3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        zm3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        zm3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    zm3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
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
