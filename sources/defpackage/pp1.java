package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class pp1 implements cv1, qm4, kj8, lx7, te, ka2 {
    public final byte a;
    public final wu1 b;

    public pp1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        wu1 wu1Var = this.b;
        qbg a7 = wu1Var.a7(qbgVar);
        ut5 J0 = pm.J0(a7, false);
        int i = J0.a;
        int i2 = J0.c;
        if (wu1Var.Vb != i || wu1Var.Wb != i2) {
            wu1Var.Vb = i;
            wu1Var.Wb = i2;
            wu1Var.q1.requestLayout();
        }
        wu1Var.w.j(a7);
        ke keVar = wu1Var.d4;
        if (keVar != null) {
            keVar.setPadding(i, 0, i2, 0);
        }
        wu1Var.G5();
        wu1Var.K5();
        wu1Var.X7();
        boolean p = a7.a.p(8);
        if (wu1Var.Ub != p) {
            wu1Var.Ub = p;
            wu1Var.q1.K();
        }
        tr1 tr1Var = wu1Var.J1;
        if (tr1Var != null) {
            fqf.b(tr1Var, a7);
        }
        return qbg.b;
    }

    @Override
    public final void a(float[] fArr) {
        wu1 wu1Var = this.b;
        fArr[1] = wu1Var.E0.getBottom() - wu1Var.kb;
        fArr[0] = (wu1Var.E0.getTop() + wu1Var.Y9) - pm.M(4.0f);
    }

    @Override
    public final void c(TLRPC.Document document) {
        this.b.C8(document);
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 4:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    wu1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                wu1Var.presentFragment(new nef(6, null));
                return;
        }
    }

    @Override
    public final boolean run() {
        wu1 wu1Var = this.b;
        if (wu1Var.h == null && !wu1Var.i8()) {
            long a = wu1Var.a();
            if (a != 777000 && a != 489000) {
                return false;
            }
            return true;
        }
        return true;
    }
}
