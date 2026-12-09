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
        dw0 dw0Var;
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
                bm.w1((hj) obj);
                return;
            case 3:
                ((sn1) obj).run();
                return;
            case 4:
                bm.w1((ck) obj);
                return;
            case 5:
                ((qp0) obj).a.y0(false);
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
                zw0 zw0Var = ((jw0) obj).e.R;
                if (zw0Var != null && (dw0Var = zw0Var.c) != null) {
                    dw0Var.z();
                    return;
                }
                return;
            case 8:
                dw0 dw0Var2 = ((rw0) obj).b.e.R.c;
                if (dw0Var2 != null) {
                    dw0Var2.z();
                    return;
                }
                return;
            case 9:
                bm.w1((t51) obj);
                return;
            case 10:
                ((sb1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                rj1 rj1Var = (rj1) obj;
                boolean g = rj1Var.x.g();
                ia9 ia9Var = rj1Var.L;
                if (!g) {
                    ia9Var.L(86);
                    rj1Var.n.d();
                    return;
                }
                ia9Var.J(0, false, false);
                return;
            case 12:
                vd2 vd2Var = (vd2) obj;
                if (vd2Var != null) {
                    vd2Var.f3(-1);
                    return;
                }
                return;
            case 13:
                e41 e41Var = ((e41[]) obj)[0];
                if (e41Var != null) {
                    e41Var.b();
                    return;
                }
                return;
            case 14:
                f32 f32Var = (f32) obj;
                f32Var.D4 = false;
                if (f32Var.E4 == dialogInterface) {
                    f32Var.E4 = null;
                    return;
                }
                return;
            case 15:
                y52 y52Var = (y52) obj;
                y52Var.e1 = null;
                y52Var.h0.post(new n52(y52Var, (byte) 3));
                return;
            case 16:
                x82 x82Var = (x82) obj;
                if (x82Var.x1 == dialogInterface) {
                    x82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((s92) obj).l0 = null;
                return;
            case 18:
                eb2 eb2Var = (eb2) obj;
                boolean g2 = eb2Var.s.g();
                ia9 ia9Var2 = eb2Var.S0;
                if (!g2) {
                    ia9Var2.L(86);
                    eb2Var.c0.e.d();
                    return;
                }
                ia9Var2.J(0, false, false);
                return;
            case 19:
                jw3 jw3Var = (jw3) obj;
                jw3Var.c2 = null;
                jw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                bm.w1((ua4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                za5 za5Var = (za5) obj;
                if (!za5Var.e) {
                    za5Var.e = true;
                    v23 v23Var = za5Var.h;
                    if (v23Var != null) {
                        v23Var.run();
                    }
                    if (!za5Var.f) {
                        za5Var.f = true;
                        za5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ki5 ki5Var = (ki5) obj;
                boolean g3 = ki5Var.O.g();
                ia9 ia9Var3 = ki5Var.S;
                if (!g3) {
                    ia9Var3.L(86);
                    ki5Var.f.d();
                    return;
                }
                ia9Var3.J(0, false, false);
                return;
            case 25:
                fa6 fa6Var = (fa6) obj;
                fa6Var.W1 = false;
                fa6Var.o2.e0 = true;
                fa6Var.v2.invalidate();
                fa6Var.o2.invalidate();
                return;
            case 26:
                am6 am6Var = (am6) obj;
                ia9 ia9Var4 = am6Var.K;
                boolean g4 = am6Var.N.g();
                oj1 oj1Var = am6Var.n;
                if (!g4) {
                    oj1Var.setAnimation(ia9Var4);
                    ia9Var4.L(86);
                    oj1Var.setOnAnimationEndListener(new ok6(am6Var, (byte) 2));
                    oj1Var.d();
                    return;
                }
                oj1Var.setAnimation(ia9Var4);
                ia9Var4.J(0, false, false);
                am6Var.M = true;
                return;
            case 27:
                ((x67) obj).s = null;
                return;
            case 28:
                ((vy0) obj).dismiss();
                return;
            default:
                ((n7b) obj).run();
                return;
        }
    }
}
