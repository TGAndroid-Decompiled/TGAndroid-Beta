package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class gj3 implements ne9, oe9, ak4, ud, u35, ty7, v35, nma, be9 {
    public final byte a;
    public final am3 b;

    public gj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        UndoView[] undoViewArr;
        am3 am3Var = this.b;
        am3Var.w.j(kbdVar);
        xv5 I0 = am.I0(kbdVar, false);
        am3Var.l4 = I0.b;
        am3Var.m4 = I0.d;
        int i = kbdVar.a.f(8).d;
        if (am3Var.n4 != i) {
            am3Var.n4 = i;
            am3Var.fragmentView.requestLayout();
        }
        am3Var.G0.setPadding(0, am3Var.l4, 0, 0);
        am3Var.v5();
        for (UndoView undoView : am3Var.z0) {
            if (undoView != null) {
                int i2 = am3Var.m4 + am3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        sk3 sk3Var = am3Var.H3;
        if (sk3Var != null) {
            qpc.b(sk3Var, kbdVar);
        }
        return kbd.b;
    }

    @Override
    public final void O(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void c(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj3.c(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean d(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override
    public final void e() {
        am3 am3Var = this.b;
        am3Var.R = true;
        am3Var.fragmentView.invalidate();
    }

    @Override
    public final int f() {
        return this.b.getThemedColor(jwb.d6);
    }

    public final void h(int i) {
        ik3 ik3Var = this.b.D1;
        if (ik3Var == null) {
            return;
        }
        if (i == 0) {
            ik3Var.Q0(true);
        } else {
            ik3Var.l2(true, false);
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 5:
                am3Var.h4();
                return;
            case 6:
            case 7:
            default:
                am3Var.getMessagesController().g2();
                am3Var.A3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        am3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        am3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    am3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
