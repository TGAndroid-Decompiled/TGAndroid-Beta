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
        tv0 tv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                return;
            case 1:
                ((qd) obj).L = null;
                return;
            case 2:
                pl.v1((vi) obj);
                return;
            case 3:
                ((hn1) obj).run();
                return;
            case 4:
                pl.v1((qj) obj);
                return;
            case 5:
                ((gp0) obj).a.y0(false);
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
                pw0 pw0Var = ((zv0) obj).e.R;
                if (pw0Var != null && (tv0Var = pw0Var.c) != null) {
                    tv0Var.z();
                    return;
                }
                return;
            case 8:
                tv0 tv0Var2 = ((hw0) obj).b.e.R.c;
                if (tv0Var2 != null) {
                    tv0Var2.z();
                    return;
                }
                return;
            case 9:
                pl.v1((j51) obj);
                return;
            case 10:
                ((ib1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                hj1 hj1Var = (hj1) obj;
                boolean g = hj1Var.x.g();
                u89 u89Var = hj1Var.L;
                if (!g) {
                    u89Var.L(86);
                    hj1Var.n.d();
                    return;
                }
                u89Var.J(0, false, false);
                return;
            case 12:
                ld2 ld2Var = (ld2) obj;
                if (ld2Var != null) {
                    ld2Var.i3(-1);
                    return;
                }
                return;
            case 13:
                u31 u31Var = ((u31[]) obj)[0];
                if (u31Var != null) {
                    u31Var.b();
                    return;
                }
                return;
            case 14:
                w22 w22Var = (w22) obj;
                w22Var.D4 = false;
                if (w22Var.E4 == dialogInterface) {
                    w22Var.E4 = null;
                    return;
                }
                return;
            case 15:
                p52 p52Var = (p52) obj;
                p52Var.e1 = null;
                p52Var.h0.post(new e52(p52Var, (byte) 3));
                return;
            case 16:
                o82 o82Var = (o82) obj;
                if (o82Var.x1 == dialogInterface) {
                    o82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((j92) obj).l0 = null;
                return;
            case 18:
                ua2 ua2Var = (ua2) obj;
                boolean g2 = ua2Var.s.g();
                u89 u89Var2 = ua2Var.S0;
                if (!g2) {
                    u89Var2.L(86);
                    ua2Var.c0.e.d();
                    return;
                }
                u89Var2.J(0, false, false);
                return;
            case 19:
                bw3 bw3Var = (bw3) obj;
                bw3Var.c2 = null;
                bw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                pl.v1((ma4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                o95 o95Var = (o95) obj;
                if (!o95Var.e) {
                    o95Var.e = true;
                    en3 en3Var = o95Var.h;
                    if (en3Var != null) {
                        en3Var.run();
                    }
                    if (!o95Var.f) {
                        o95Var.f = true;
                        o95Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ah5 ah5Var = (ah5) obj;
                boolean g3 = ah5Var.O.g();
                u89 u89Var3 = ah5Var.S;
                if (!g3) {
                    u89Var3.L(86);
                    ah5Var.f.d();
                    return;
                }
                u89Var3.J(0, false, false);
                return;
            case 25:
                u86 u86Var = (u86) obj;
                u86Var.W1 = false;
                u86Var.o2.e0 = true;
                u86Var.v2.invalidate();
                u86Var.o2.invalidate();
                return;
            case 26:
                pk6 pk6Var = (pk6) obj;
                u89 u89Var4 = pk6Var.K;
                boolean g4 = pk6Var.N.g();
                ej1 ej1Var = pk6Var.n;
                if (!g4) {
                    ej1Var.setAnimation(u89Var4);
                    u89Var4.L(86);
                    ej1Var.setOnAnimationEndListener(new ej6(pk6Var, (byte) 2));
                    ej1Var.d();
                    return;
                }
                ej1Var.setAnimation(u89Var4);
                u89Var4.J(0, false, false);
                pk6Var.M = true;
                return;
            case 27:
                ((n57) obj).s = null;
                return;
            case 28:
                ((ly0) obj).dismiss();
                return;
            default:
                ((icb) obj).run();
                return;
        }
    }
}
