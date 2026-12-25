package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class vr1 implements et4, au8, a78, we, be2 {
    public final byte a;
    public final wx1 b;

    public vr1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 4:
                wx1Var.z8(document);
                return;
            default:
                wx1Var.A8(document);
                return;
        }
    }

    @Override
    public final void b(float[] fArr) {
        wx1 wx1Var = this.b;
        fArr[1] = wx1Var.E0.getBottom() - wx1Var.jb;
        fArr[0] = (wx1Var.E0.getTop() + wx1Var.X9) - cn.M(4.0f);
    }

    @Override
    public final boolean mo5run() {
        wx1 wx1Var = this.b;
        if (wx1Var.h == null && !wx1Var.f8()) {
            long a = wx1Var.a();
            if (a != 777000 && a != 489000) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    wx1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                wx1Var.presentFragment(new lrc(6, null));
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        wx1 wx1Var = this.b;
        ipd X6 = wx1Var.X6(ipdVar);
        x26 J0 = cn.J0(X6, false);
        int i = J0.a;
        int i2 = J0.c;
        if (wx1Var.Ub != i || wx1Var.Vb != i2) {
            wx1Var.Ub = i;
            wx1Var.Vb = i2;
            wx1Var.q1.requestLayout();
        }
        wx1Var.w.j(X6);
        me meVar = wx1Var.d4;
        if (meVar != null) {
            meVar.setPadding(i, 0, i2, 0);
        }
        wx1Var.F5();
        wx1Var.J5();
        wx1Var.U7();
        boolean p = X6.a.p(8);
        if (wx1Var.Tb != p) {
            wx1Var.Tb = p;
            wx1Var.q1.K();
        }
        eu1 eu1Var = wx1Var.J1;
        if (eu1Var != null) {
            b3d.b(eu1Var, X6);
        }
        return ipd.b;
    }
}
