package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class cj3 implements rd9, sd9, wj4, td, p25, by7, q25, yla, fd9 {
    public final byte a;
    public final xl3 b;

    public cj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void c(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj3.c(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override
    public final void e() {
        xl3 xl3Var = this.b;
        xl3Var.R = true;
        xl3Var.fragmentView.invalidate();
    }

    public final void g(int i) {
        fk3 fk3Var = this.b.D1;
        if (fk3Var == null) {
            return;
        }
        if (i == 0) {
            fk3Var.Q0(true);
        } else {
            fk3Var.l2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final int i() {
        return this.b.getThemedColor(svb.d6);
    }

    @Override
    public final void j(int i) {
        this.b.C3(i);
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 5:
                xl3Var.g4();
                return;
            case 6:
            case 7:
            default:
                xl3Var.getMessagesController().g2();
                xl3Var.z3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        xl3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        xl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    xl3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        UndoView[] undoViewArr;
        xl3 xl3Var = this.b;
        xl3Var.w.j(zadVar);
        uu5 I0 = ul.I0(zadVar, false);
        xl3Var.l4 = I0.b;
        xl3Var.m4 = I0.d;
        int i = zadVar.a.f(8).d;
        if (xl3Var.n4 != i) {
            xl3Var.n4 = i;
            xl3Var.fragmentView.requestLayout();
        }
        xl3Var.G0.setPadding(0, xl3Var.l4, 0, 0);
        xl3Var.u5();
        for (UndoView undoView : xl3Var.z0) {
            if (undoView != null) {
                int i2 = xl3Var.m4 + xl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null) {
            gpc.b(pk3Var, zadVar);
        }
        return zad.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
