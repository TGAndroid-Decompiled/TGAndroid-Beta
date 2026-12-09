package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class hq1 implements cm8, gz7, vd, wb2 {
    public final byte a;
    public final kw1 b;

    public hq1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 3:
                kw1Var.r8(document);
                return;
            default:
                kw1Var.s8(document);
                return;
        }
    }

    @Override
    public final void b(float[] fArr) {
        kw1 kw1Var = this.b;
        fArr[1] = kw1Var.A0.getBottom() - kw1Var.ab;
        fArr[0] = (kw1Var.A0.getTop() + kw1Var.R9) - bm.M(4.0f);
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        kw1 kw1Var = this.b;
        sbd Q6 = kw1Var.Q6(sbdVar);
        yv5 I0 = bm.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (kw1Var.Lb != i || kw1Var.Mb != i2) {
            kw1Var.Lb = i;
            kw1Var.Mb = i2;
            kw1Var.m1.requestLayout();
        }
        kw1Var.w.j(Q6);
        kd kdVar = kw1Var.Z3;
        if (kdVar != null) {
            kdVar.setPadding(i, 0, i2, 0);
        }
        kw1Var.z5();
        kw1Var.D5();
        kw1Var.O7();
        boolean p = Q6.a.p(8);
        if (kw1Var.Kb != p) {
            kw1Var.Kb = p;
            kw1Var.m1.K();
        }
        ts1 ts1Var = kw1Var.F1;
        if (ts1Var != null) {
            aqc.b(ts1Var, Q6);
        }
        return sbd.b;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    kw1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                kw1Var.presentFragment(new fgc(6, null));
                return;
        }
    }
}
