package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class di3 implements ib9, jb9, qi4, ed, g15, uv7, h15, pja, wa9 {
    public final byte a;
    public final yk3 b;

    public di3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean c(int i, View view) {
        this.b.M3(i);
        return false;
    }

    @Override
    public final void e() {
        yk3 yk3Var = this.b;
        yk3Var.R = true;
        yk3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        gj3 gj3Var = this.b.D1;
        if (gj3Var == null) {
            return;
        }
        if (i == 0) {
            gj3Var.R0(true);
        } else {
            gj3Var.n2(true, false);
        }
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(ctb.d6);
    }

    @Override
    public final void h(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di3.h(float, float, int, android.view.View):void");
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.s5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void o(int i) {
        this.b.C3(i);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        UndoView[] undoViewArr;
        yk3 yk3Var = this.b;
        yk3Var.w.j(e8dVar);
        lt5 I0 = gl.I0(e8dVar, false);
        yk3Var.l4 = I0.b;
        yk3Var.m4 = I0.d;
        int i = e8dVar.a.f(8).d;
        if (yk3Var.n4 != i) {
            yk3Var.n4 = i;
            yk3Var.fragmentView.requestLayout();
        }
        yk3Var.G0.setPadding(0, yk3Var.l4, 0, 0);
        yk3Var.t5();
        for (UndoView undoView : yk3Var.z0) {
            if (undoView != null) {
                int i2 = yk3Var.m4 + yk3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var != null) {
            lmc.b(qj3Var, e8dVar);
        }
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 5:
                yk3Var.f4();
                return;
            case 6:
            case 7:
            default:
                yk3Var.getMessagesController().g2();
                yk3Var.z3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        yk3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        yk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    yk3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
