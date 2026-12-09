package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class hj3 implements we9, xe9, ak4, vd, u35, gz7, v35, uma, ke9 {
    public final byte a;
    public final bm3 b;

    public hj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void c(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj3.c(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override
    public final void e() {
        bm3 bm3Var = this.b;
        bm3Var.R = true;
        bm3Var.fragmentView.invalidate();
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        UndoView[] undoViewArr;
        bm3 bm3Var = this.b;
        bm3Var.w.j(sbdVar);
        yv5 I0 = bm.I0(sbdVar, false);
        bm3Var.l4 = I0.b;
        bm3Var.m4 = I0.d;
        int i = sbdVar.a.f(8).d;
        if (bm3Var.n4 != i) {
            bm3Var.n4 = i;
            bm3Var.fragmentView.requestLayout();
        }
        bm3Var.G0.setPadding(0, bm3Var.l4, 0, 0);
        bm3Var.u5();
        for (UndoView undoView : bm3Var.z0) {
            if (undoView != null) {
                int i2 = bm3Var.m4 + bm3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null) {
            aqc.b(tk3Var, sbdVar);
        }
        return sbd.b;
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(nwb.d6);
    }

    public final void h(int i) {
        jk3 jk3Var = this.b.D1;
        if (jk3Var == null) {
            return;
        }
        if (i == 0) {
            jk3Var.Q0(true);
        } else {
            jk3Var.l2(true, false);
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 5:
                bm3Var.g4();
                return;
            case 6:
            case 7:
            default:
                bm3Var.getMessagesController().g2();
                bm3Var.z3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        bm3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bm3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    bm3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void p(int i) {
        this.b.C3(i);
    }

    @Override
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
