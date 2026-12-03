package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
public final class vp1 implements fj8, kw7, md {
    public final byte a;
    public final bw1 b;

    public vp1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void a(float[] fArr) {
        bw1 bw1Var = this.b;
        fArr[1] = bw1Var.A0.getBottom() - bw1Var.ab;
        fArr[0] = (bw1Var.A0.getTop() + bw1Var.R9) - ol.M(4.0f);
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bw1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 3:
                ss1 ss1Var = bw1Var.E0;
                if (ss1Var != null) {
                    ss1Var.callOnClick();
                    return;
                }
                return;
            case 4:
                bw1Var.finishFragment();
                return;
            default:
                bw1Var.presentFragment(new odc(6, null));
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        bw1 bw1Var = this.b;
        d9d Q6 = bw1Var.Q6(d9dVar);
        eu5 I0 = ol.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (bw1Var.Gb != i || bw1Var.Hb != i2) {
            bw1Var.Gb = i;
            bw1Var.Hb = i2;
            bw1Var.m1.requestLayout();
        }
        bw1Var.w.j(Q6);
        gd gdVar = bw1Var.Z3;
        if (gdVar != null) {
            gdVar.setPadding(i, 0, i2, 0);
        }
        bw1Var.z5();
        bw1Var.D5();
        bw1Var.O7();
        boolean p = Q6.a.p(8);
        if (bw1Var.Fb != p) {
            bw1Var.Fb = p;
            bw1Var.m1.S();
        }
        is1 is1Var = bw1Var.F1;
        if (is1Var != null) {
            jnc.b(is1Var, Q6);
        }
        return d9d.b;
    }
}
