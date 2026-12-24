package defpackage;

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
public final class o1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        yv0 yv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                return;
            case 1:
                ((de) obj).L = null;
                return;
            case 2:
                bm.x1((hj) obj);
                return;
            case 3:
                ((an1) obj).run();
                return;
            case 4:
                bm.x1((ck) obj);
                return;
            case 5:
                ((pp0) obj).a.z0(false);
                return;
            case 6:
                Runnable[] runnableArr = (Runnable[]) obj;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[0] = null;
                    return;
                }
                return;
            case 7:
                vw0 vw0Var = ((ew0) obj).e.R;
                if (vw0Var != null && (yv0Var = vw0Var.c) != null) {
                    yv0Var.z();
                    return;
                }
                return;
            case 8:
                yv0 yv0Var2 = ((mw0) obj).b.e.R.c;
                if (yv0Var2 != null) {
                    yv0Var2.z();
                    return;
                }
                return;
            case 9:
                bm.x1((q51) obj);
                return;
            case 10:
                ((sb1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                pj1 pj1Var = (pj1) obj;
                boolean g = pj1Var.w.g();
                cd9 cd9Var = pj1Var.K;
                if (!g) {
                    cd9Var.L(86);
                    pj1Var.h.d();
                    return;
                }
                cd9Var.J(0, false, false);
                return;
            case 12:
                yd2 yd2Var = (yd2) obj;
                if (yd2Var != null) {
                    yd2Var.t3(-1);
                    return;
                }
                return;
            case 13:
                b41 b41Var = ((b41[]) obj)[0];
                if (b41Var != null) {
                    b41Var.b();
                    return;
                }
                return;
            case 14:
                u22 u22Var = (u22) obj;
                u22Var.D4 = false;
                if (u22Var.E4 == dialogInterface) {
                    u22Var.E4 = null;
                    return;
                }
                return;
            case 15:
                o52 o52Var = (o52) obj;
                o52Var.e1 = null;
                o52Var.h0.post(new d52(o52Var, (byte) 3));
                return;
            case 16:
                q82 q82Var = (q82) obj;
                if (q82Var.x1 == dialogInterface) {
                    q82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((l92) obj).l0 = null;
                return;
            case 18:
                eb2 eb2Var = (eb2) obj;
                boolean g2 = eb2Var.s.g();
                cd9 cd9Var2 = eb2Var.T0;
                if (!g2) {
                    cd9Var2.L(86);
                    eb2Var.d0.e.d();
                    return;
                }
                cd9Var2.J(0, false, false);
                return;
            case 19:
                zw3 zw3Var = (zw3) obj;
                zw3Var.c2 = null;
                zw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                bm.x1((hb4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                cc5 cc5Var = (cc5) obj;
                if (!cc5Var.e) {
                    cc5Var.e = true;
                    d33 d33Var = cc5Var.h;
                    if (d33Var != null) {
                        d33Var.run();
                    }
                    if (!cc5Var.f) {
                        cc5Var.f = true;
                        cc5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                uj5 uj5Var = (uj5) obj;
                boolean g3 = uj5Var.M.g();
                cd9 cd9Var3 = uj5Var.Q;
                if (!g3) {
                    cd9Var3.L(86);
                    uj5Var.f.d();
                    return;
                }
                cd9Var3.J(0, false, false);
                return;
            case 25:
                qb6 qb6Var = (qb6) obj;
                qb6Var.W1 = false;
                qb6Var.o2.e0 = true;
                qb6Var.v2.invalidate();
                qb6Var.o2.invalidate();
                return;
            case 26:
                nn6 nn6Var = (nn6) obj;
                cd9 cd9Var4 = nn6Var.L;
                boolean g4 = nn6Var.O.g();
                lj1 lj1Var = nn6Var.n;
                if (!g4) {
                    lj1Var.setAnimation(cd9Var4);
                    cd9Var4.L(86);
                    lj1Var.setOnAnimationEndListener(new am6(nn6Var, (byte) 2));
                    lj1Var.d();
                    return;
                }
                lj1Var.setAnimation(cd9Var4);
                cd9Var4.J(0, false, false);
                nn6Var.N = true;
                return;
            case 27:
                ((p87) obj).s = null;
                return;
            case 28:
                ((ry0) obj).dismiss();
                return;
            default:
                ((mcb) obj).run();
                return;
        }
    }
}
