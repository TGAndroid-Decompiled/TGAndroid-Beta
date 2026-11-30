package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class gh3 implements a99, b99, lh4, ed, oz4, it7, pz4, eha, p89 {
    public final byte a;
    public final dk3 b;

    public gh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        UndoView[] undoViewArr;
        dk3 dk3Var = this.b;
        dk3Var.w.j(i5dVar);
        lr5 I0 = gl.I0(i5dVar, false);
        dk3Var.l4 = I0.b;
        dk3Var.m4 = I0.d;
        int i = i5dVar.a.f(8).d;
        if (dk3Var.n4 != i) {
            dk3Var.n4 = i;
            dk3Var.fragmentView.requestLayout();
        }
        dk3Var.G0.setPadding(0, dk3Var.l4, 0, 0);
        dk3Var.t5();
        for (UndoView undoView : dk3Var.z0) {
            if (undoView != null) {
                int i2 = dk3Var.m4 + dk3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null) {
            zjc.b(ui3Var, i5dVar);
        }
        return i5d.b;
    }

    @Override
    public final void d(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh3.d(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean e(int i, View view) {
        this.b.M3(i);
        return false;
    }

    @Override
    public final void f() {
        dk3 dk3Var = this.b;
        dk3Var.R = true;
        dk3Var.fragmentView.invalidate();
    }

    public final void g(int i) {
        ki3 ki3Var = this.b.D1;
        if (ki3Var == null) {
            return;
        }
        if (i == 0) {
            ki3Var.R0(true);
        } else {
            ki3Var.n2(true, false);
        }
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(pqb.d6);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.s5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void q(int i) {
        this.b.C3(i);
    }

    @Override
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 5:
                dk3Var.f4();
                return;
            case 6:
            case 7:
            default:
                dk3Var.getMessagesController().g2();
                dk3Var.z3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        dk3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        dk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    dk3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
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
