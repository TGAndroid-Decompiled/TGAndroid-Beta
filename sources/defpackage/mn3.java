package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class mn3 implements jo9, ko9, mp4, we, ga5, x78, ha5, sxa, yn9 {
    public final byte a;
    public final gq3 b;

    public mn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        UndoView[] undoViewArr;
        gq3 gq3Var = this.b;
        gq3Var.w.j(rqdVar);
        b36 J0 = cn.J0(rqdVar, false);
        gq3Var.o4 = J0.b;
        gq3Var.p4 = J0.d;
        int i = rqdVar.a.f(8).d;
        if (gq3Var.q4 != i) {
            gq3Var.q4 = i;
            gq3Var.fragmentView.requestLayout();
        }
        gq3Var.J0.setPadding(0, gq3Var.o4, 0, 0);
        gq3Var.C5();
        for (UndoView undoView : gq3Var.C0) {
            if (undoView != null) {
                int i2 = gq3Var.p4 + gq3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null) {
            m4d.b(yo3Var, rqdVar);
        }
        return rqd.b;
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
        gq3 gq3Var = this.b;
        gq3Var.U = true;
        gq3Var.fragmentView.invalidate();
    }

    @Override
    public final void f(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn3.f(float, float, int, android.view.View):void");
    }

    public final void g(int i) {
        oo3 oo3Var = this.b.G1;
        if (oo3Var == null) {
            return;
        }
        if (i == 0) {
            oo3Var.U0(true);
        } else {
            oo3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final int i() {
        return this.b.getThemedColor(l8c.X5);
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
        gq3 gq3Var = this.b;
        switch (b) {
            case 5:
                gq3Var.o4();
                return;
            case 6:
            case 7:
            default:
                gq3Var.getMessagesController().j2();
                gq3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        gq3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        gq3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    gq3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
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
