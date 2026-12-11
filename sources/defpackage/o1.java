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
        cw0 cw0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                return;
            case 1:
                ((ce) obj).L = null;
                return;
            case 2:
                am.w1((gj) obj);
                return;
            case 3:
                ((pn1) obj).run();
                return;
            case 4:
                am.w1((bk) obj);
                return;
            case 5:
                ((rp0) obj).a.z0(false);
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
                zw0 zw0Var = ((iw0) obj).e.R;
                if (zw0Var != null && (cw0Var = zw0Var.c) != null) {
                    cw0Var.z();
                    return;
                }
                return;
            case 8:
                cw0 cw0Var2 = ((qw0) obj).b.e.R.c;
                if (cw0Var2 != null) {
                    cw0Var2.z();
                    return;
                }
                return;
            case 9:
                am.w1((t51) obj);
                return;
            case 10:
                ((sb1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                pj1 pj1Var = (pj1) obj;
                boolean g = pj1Var.w.g();
                z99 z99Var = pj1Var.K;
                if (!g) {
                    z99Var.L(86);
                    pj1Var.h.d();
                    return;
                }
                z99Var.J(0, false, false);
                return;
            case 12:
                td2 td2Var = (td2) obj;
                if (td2Var != null) {
                    td2Var.j3(-1);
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
                b32 b32Var = (b32) obj;
                b32Var.D4 = false;
                if (b32Var.E4 == dialogInterface) {
                    b32Var.E4 = null;
                    return;
                }
                return;
            case 15:
                u52 u52Var = (u52) obj;
                u52Var.e1 = null;
                u52Var.h0.post(new j52(u52Var, (byte) 3));
                return;
            case 16:
                v82 v82Var = (v82) obj;
                if (v82Var.x1 == dialogInterface) {
                    v82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((q92) obj).l0 = null;
                return;
            case 18:
                cb2 cb2Var = (cb2) obj;
                boolean g2 = cb2Var.s.g();
                z99 z99Var2 = cb2Var.S0;
                if (!g2) {
                    z99Var2.L(86);
                    cb2Var.c0.e.d();
                    return;
                }
                z99Var2.J(0, false, false);
                return;
            case 19:
                hw3 hw3Var = (hw3) obj;
                hw3Var.c2 = null;
                hw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                am.w1((ta4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                ya5 ya5Var = (ya5) obj;
                if (!ya5Var.e) {
                    ya5Var.e = true;
                    t23 t23Var = ya5Var.h;
                    if (t23Var != null) {
                        t23Var.run();
                    }
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        ya5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ji5 ji5Var = (ji5) obj;
                boolean g3 = ji5Var.M.g();
                z99 z99Var3 = ji5Var.Q;
                if (!g3) {
                    z99Var3.L(86);
                    ji5Var.f.d();
                    return;
                }
                z99Var3.J(0, false, false);
                return;
            case 25:
                da6 da6Var = (da6) obj;
                da6Var.W1 = false;
                da6Var.o2.e0 = true;
                da6Var.v2.invalidate();
                da6Var.o2.invalidate();
                return;
            case 26:
                zl6 zl6Var = (zl6) obj;
                z99 z99Var4 = zl6Var.K;
                boolean g4 = zl6Var.N.g();
                lj1 lj1Var = zl6Var.n;
                if (!g4) {
                    lj1Var.setAnimation(z99Var4);
                    z99Var4.L(86);
                    lj1Var.setOnAnimationEndListener(new nk6(zl6Var, (byte) 2));
                    lj1Var.d();
                    return;
                }
                lj1Var.setAnimation(z99Var4);
                z99Var4.J(0, false, false);
                zl6Var.M = true;
                return;
            case 27:
                ((l67) obj).s = null;
                return;
            case 28:
                ((vy0) obj).dismiss();
                return;
            default:
                ((lab) obj).run();
                return;
        }
    }
}
