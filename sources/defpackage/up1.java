package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
public final class up1 implements mg8, st7, fe {
    public final byte a;
    public final zv1 b;

    public up1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        zv1 zv1Var = this.b;
        t5d Q6 = zv1Var.Q6(t5dVar);
        gs5 H0 = hm.H0(Q6, false);
        int i = H0.a;
        int i2 = H0.c;
        if (zv1Var.Db != i || zv1Var.Eb != i2) {
            zv1Var.Db = i;
            zv1Var.Eb = i2;
            zv1Var.m1.requestLayout();
        }
        zv1Var.w.j(Q6);
        zd zdVar = zv1Var.Z3;
        if (zdVar != null) {
            zdVar.setPadding(i, 0, i2, 0);
        }
        zv1Var.z5();
        zv1Var.D5();
        zv1Var.P7();
        boolean p = Q6.a.p(8);
        if (zv1Var.Cb != p) {
            zv1Var.Cb = p;
            zv1Var.m1.R();
        }
        is1 is1Var = zv1Var.F1;
        if (is1Var != null) {
            lkc.b(is1Var, Q6);
        }
        return t5d.b;
    }

    @Override
    public final void a(float[] fArr) {
        zv1 zv1Var = this.b;
        fArr[1] = zv1Var.A0.getBottom() - zv1Var.Za;
        fArr[0] = (zv1Var.A0.getTop() + zv1Var.Q9) - hm.L(4.0f);
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zv1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 3:
                ss1 ss1Var = zv1Var.E0;
                if (ss1Var != null) {
                    ss1Var.callOnClick();
                    return;
                }
                return;
            case 4:
                zv1Var.finishFragment();
                return;
            default:
                zv1Var.presentFragment(new rac(6, null));
                return;
        }
    }
}
