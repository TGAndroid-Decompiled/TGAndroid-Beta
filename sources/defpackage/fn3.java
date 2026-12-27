package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class fn3 implements do9, eo9, ep4, ve, aa5, s78, ba5, jxa, sn9 {
    public final byte a;
    public final zp3 b;

    public fn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        UndoView[] undoViewArr;
        zp3 zp3Var = this.b;
        zp3Var.w.j(w9fVar);
        t26 J0 = an.J0(w9fVar, false);
        zp3Var.o4 = J0.b;
        zp3Var.p4 = J0.d;
        int i = w9fVar.a.f(8).d;
        if (zp3Var.q4 != i) {
            zp3Var.q4 = i;
            zp3Var.fragmentView.requestLayout();
        }
        zp3Var.J0.setPadding(0, zp3Var.o4, 0, 0);
        zp3Var.C5();
        for (UndoView undoView : zp3Var.C0) {
            if (undoView != null) {
                int i2 = zp3Var.p4 + zp3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null) {
            sne.b(ro3Var, w9fVar);
        }
        return w9f.b;
    }

    @Override
    public final int c() {
        return this.b.getThemedColor(ord.X5);
    }

    @Override
    public final void d(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn3.d(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean e(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override
    public final void f() {
        zp3 zp3Var = this.b;
        zp3Var.U = true;
        zp3Var.fragmentView.invalidate();
    }

    public final void h(int i) {
        ho3 ho3Var = this.b.G1;
        if (ho3Var == null) {
            return;
        }
        if (i == 0) {
            ho3Var.U0(true);
        } else {
            ho3Var.s2(true, false);
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 5:
                zp3Var.o4();
                return;
            case 6:
            case 7:
            default:
                zp3Var.getMessagesController().k2();
                zp3Var.H3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        zp3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        zp3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    zp3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
