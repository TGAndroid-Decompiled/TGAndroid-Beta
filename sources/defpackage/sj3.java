package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class sj3 implements pf9, qf9, mk4, vd, f45, sz7, g45, xna, df9 {
    public final byte a;
    public final nm3 b;

    public sj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final boolean c(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override
    public final void e() {
        nm3 nm3Var = this.b;
        nm3Var.R = true;
        nm3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        vk3 vk3Var = this.b.D1;
        if (vk3Var == null) {
            return;
        }
        if (i == 0) {
            vk3Var.Q0(true);
        } else {
            vk3Var.l2(true, false);
        }
    }

    @Override
    public final void g(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj3.g(float, float, int, android.view.View):void");
    }

    @Override
    public final int h() {
        return this.b.getThemedColor(vxb.X5);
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
        nm3 nm3Var = this.b;
        switch (b) {
            case 5:
                nm3Var.h4();
                return;
            case 6:
            case 7:
            default:
                nm3Var.getMessagesController().g2();
                nm3Var.A3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        nm3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        nm3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    nm3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void q(int i) {
        this.b.D3(i);
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        UndoView[] undoViewArr;
        nm3 nm3Var = this.b;
        nm3Var.w.j(eddVar);
        sw5 I0 = bm.I0(eddVar, false);
        nm3Var.l4 = I0.b;
        nm3Var.m4 = I0.d;
        int i = eddVar.a.f(8).d;
        if (nm3Var.n4 != i) {
            nm3Var.n4 = i;
            nm3Var.fragmentView.requestLayout();
        }
        nm3Var.G0.setPadding(0, nm3Var.l4, 0, 0);
        nm3Var.v5();
        for (UndoView undoView : nm3Var.z0) {
            if (undoView != null) {
                int i2 = nm3Var.m4 + nm3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        fl3 fl3Var = nm3Var.H3;
        if (fl3Var != null) {
            jrc.b(fl3Var, eddVar);
        }
        return edd.b;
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
