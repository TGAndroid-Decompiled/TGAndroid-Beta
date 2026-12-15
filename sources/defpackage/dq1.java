package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class dq1 implements wm8, wz7, vd, yb2 {
    public final byte a;
    public final gw1 b;

    public dq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 3:
                gw1Var.o8(document);
                return;
            default:
                gw1Var.p8(document);
                return;
        }
    }

    @Override
    public final void b(float[] fArr) {
        gw1 gw1Var = this.b;
        fArr[1] = gw1Var.A0.getBottom() - gw1Var.db;
        fArr[0] = (gw1Var.A0.getTop() + gw1Var.R9) - bm.M(4.0f);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    gw1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                gw1Var.presentFragment(new vhc(6, null));
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        gw1 gw1Var = this.b;
        pdd P6 = gw1Var.P6(pddVar);
        vw5 I0 = bm.I0(P6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (gw1Var.Ob != i || gw1Var.Pb != i2) {
            gw1Var.Ob = i;
            gw1Var.Pb = i2;
            gw1Var.m1.requestLayout();
        }
        gw1Var.w.j(P6);
        kd kdVar = gw1Var.Z3;
        if (kdVar != null) {
            kdVar.setPadding(i, 0, i2, 0);
        }
        gw1Var.y5();
        gw1Var.C5();
        gw1Var.L7();
        boolean p = P6.a.p(8);
        if (gw1Var.Nb != p) {
            gw1Var.Nb = p;
            gw1Var.m1.K();
        }
        rs1 rs1Var = gw1Var.F1;
        if (rs1Var != null) {
            trc.b(rs1Var, P6);
        }
        return pdd.b;
    }
}
