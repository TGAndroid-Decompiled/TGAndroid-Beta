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
                ((de) obj).L = null;
                return;
            case 2:
                bm.w1((hj) obj);
                return;
            case 3:
                ((on1) obj).run();
                return;
            case 4:
                bm.w1((ck) obj);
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
                bm.w1((t51) obj);
                return;
            case 10:
                ((vb1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                sj1 sj1Var = (sj1) obj;
                boolean g = sj1Var.w.g();
                db9 db9Var = sj1Var.K;
                if (!g) {
                    db9Var.L(86);
                    sj1Var.h.d();
                    return;
                }
                db9Var.J(0, false, false);
                return;
            case 12:
                yd2 yd2Var = (yd2) obj;
                if (yd2Var != null) {
                    yd2Var.k3(-1);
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
                fb2 fb2Var = (fb2) obj;
                boolean g2 = fb2Var.s.g();
                db9 db9Var2 = fb2Var.S0;
                if (!g2) {
                    db9Var2.L(86);
                    fb2Var.c0.e.d();
                    return;
                }
                db9Var2.J(0, false, false);
                return;
            case 19:
                xw3 xw3Var = (xw3) obj;
                xw3Var.c2 = null;
                xw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                bm.w1((jb4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                sb5 sb5Var = (sb5) obj;
                if (!sb5Var.e) {
                    sb5Var.e = true;
                    f33 f33Var = sb5Var.h;
                    if (f33Var != null) {
                        f33Var.run();
                    }
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        sb5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                gj5 gj5Var = (gj5) obj;
                boolean g3 = gj5Var.M.g();
                db9 db9Var3 = gj5Var.Q;
                if (!g3) {
                    db9Var3.L(86);
                    gj5Var.f.d();
                    return;
                }
                db9Var3.J(0, false, false);
                return;
            case 25:
                bb6 bb6Var = (bb6) obj;
                bb6Var.W1 = false;
                bb6Var.o2.e0 = true;
                bb6Var.v2.invalidate();
                bb6Var.o2.invalidate();
                return;
            case 26:
                xm6 xm6Var = (xm6) obj;
                db9 db9Var4 = xm6Var.K;
                boolean g4 = xm6Var.N.g();
                oj1 oj1Var = xm6Var.n;
                if (!g4) {
                    oj1Var.setAnimation(db9Var4);
                    db9Var4.L(86);
                    oj1Var.setOnAnimationEndListener(new ll6(xm6Var, (byte) 2));
                    oj1Var.d();
                    return;
                }
                oj1Var.setAnimation(db9Var4);
                db9Var4.J(0, false, false);
                xm6Var.M = true;
                return;
            case 27:
                ((j77) obj).s = null;
                return;
            case 28:
                ((vy0) obj).dismiss();
                return;
            default:
                ((x8b) obj).run();
                return;
        }
    }
}
