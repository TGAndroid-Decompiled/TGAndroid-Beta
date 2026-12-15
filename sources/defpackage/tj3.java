package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class tj3 implements vf9, wf9, pk4, vd, k45, yz7, l45, doa, jf9 {
    public final byte a;
    public final om3 b;

    public tj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final boolean c(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override
    public final void e() {
        om3 om3Var = this.b;
        om3Var.R = true;
        om3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        wk3 wk3Var = this.b.D1;
        if (wk3Var == null) {
            return;
        }
        if (i == 0) {
            wk3Var.Q0(true);
        } else {
            wk3Var.l2(true, false);
        }
    }

    @Override
    public final void g(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj3.g(float, float, int, android.view.View):void");
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(gyb.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 5:
                om3Var.h4();
                return;
            case 6:
            case 7:
            default:
                om3Var.getMessagesController().g2();
                om3Var.A3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        om3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        om3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    om3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void q(int i) {
        this.b.D3(i);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        UndoView[] undoViewArr;
        om3 om3Var = this.b;
        om3Var.w.j(rddVar);
        xw5 I0 = bm.I0(rddVar, false);
        om3Var.l4 = I0.b;
        om3Var.m4 = I0.d;
        int i = rddVar.a.f(8).d;
        if (om3Var.n4 != i) {
            om3Var.n4 = i;
            om3Var.fragmentView.requestLayout();
        }
        om3Var.G0.setPadding(0, om3Var.l4, 0, 0);
        om3Var.v5();
        for (UndoView undoView : om3Var.z0) {
            if (undoView != null) {
                int i2 = om3Var.m4 + om3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        gl3 gl3Var = om3Var.H3;
        if (gl3Var != null) {
            vrc.b(gl3Var, rddVar);
        }
        return rdd.b;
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
