package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class gi3 implements j99, k99, uh4, fe, k05, st7, l05, lha, w89 {
    public final byte a;
    public final bl3 b;

    public gi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        UndoView[] undoViewArr;
        bl3 bl3Var = this.b;
        bl3Var.w.j(t5dVar);
        gs5 H0 = hm.H0(t5dVar, false);
        bl3Var.l4 = H0.b;
        bl3Var.m4 = H0.d;
        int i = t5dVar.a.f(8).d;
        if (bl3Var.n4 != i) {
            bl3Var.n4 = i;
            bl3Var.fragmentView.requestLayout();
        }
        bl3Var.G0.setPadding(0, bl3Var.l4, 0, 0);
        bl3Var.u5();
        for (UndoView undoView : bl3Var.z0) {
            if (undoView != null) {
                int i2 = bl3Var.m4 + bl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null) {
            lkc.b(sj3Var, t5dVar);
        }
        return t5d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.N3(i);
        return false;
    }

    public final void e(int i) {
        ij3 ij3Var = this.b.D1;
        if (ij3Var == null) {
            return;
        }
        if (i == 0) {
            ij3Var.R0(true);
        } else {
            ij3Var.p2(true, false);
        }
    }

    @Override
    public final void f() {
        bl3 bl3Var = this.b;
        bl3Var.R = true;
        bl3Var.fragmentView.invalidate();
    }

    public final void g(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void h(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi3.h(float, float, int, android.view.View):void");
    }

    @Override
    public final int i() {
        return this.b.getThemedColor(brb.d6);
    }

    @Override
    public final void p(int i) {
        this.b.D3(i);
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 5:
                bl3Var.g4();
                return;
            case 6:
            case 7:
            default:
                bl3Var.getMessagesController().h2();
                bl3Var.A3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        bl3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    bl3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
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
