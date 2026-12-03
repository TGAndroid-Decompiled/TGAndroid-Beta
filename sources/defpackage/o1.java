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
                ((jn1) obj).run();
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
                ij1 ij1Var = (ij1) obj;
                boolean g = ij1Var.x.g();
                l79 l79Var = ij1Var.L;
                if (!g) {
                    l79Var.L(86);
                    ij1Var.n.d();
                    return;
                }
                l79Var.J(0, false, false);
                return;
            case 12:
                md2 md2Var = (md2) obj;
                if (md2Var != null) {
                    md2Var.i3(-1);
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
                x22 x22Var = (x22) obj;
                x22Var.D4 = false;
                if (x22Var.E4 == dialogInterface) {
                    x22Var.E4 = null;
                    return;
                }
                return;
            case 15:
                q52 q52Var = (q52) obj;
                q52Var.e1 = null;
                q52Var.h0.post(new f52(q52Var, (byte) 3));
                return;
            case 16:
                p82 p82Var = (p82) obj;
                if (p82Var.x1 == dialogInterface) {
                    p82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((k92) obj).l0 = null;
                return;
            case 18:
                va2 va2Var = (va2) obj;
                boolean g2 = va2Var.s.g();
                l79 l79Var2 = va2Var.S0;
                if (!g2) {
                    l79Var2.L(86);
                    va2Var.c0.e.d();
                    return;
                }
                l79Var2.J(0, false, false);
                return;
            case 19:
                aw3 aw3Var = (aw3) obj;
                aw3Var.c2 = null;
                aw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                pl.v1((na4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                g95 g95Var = (g95) obj;
                if (!g95Var.e) {
                    g95Var.e = true;
                    fn3 fn3Var = g95Var.h;
                    if (fn3Var != null) {
                        fn3Var.run();
                    }
                    if (!g95Var.f) {
                        g95Var.f = true;
                        g95Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                tg5 tg5Var = (tg5) obj;
                boolean g3 = tg5Var.O.g();
                l79 l79Var3 = tg5Var.S;
                if (!g3) {
                    l79Var3.L(86);
                    tg5Var.f.d();
                    return;
                }
                l79Var3.J(0, false, false);
                return;
            case 25:
                k86 k86Var = (k86) obj;
                k86Var.W1 = false;
                k86Var.o2.e0 = true;
                k86Var.v2.invalidate();
                k86Var.o2.invalidate();
                return;
            case 26:
                fk6 fk6Var = (fk6) obj;
                l79 l79Var4 = fk6Var.K;
                boolean g4 = fk6Var.N.g();
                fj1 fj1Var = fk6Var.n;
                if (!g4) {
                    fj1Var.setAnimation(l79Var4);
                    l79Var4.L(86);
                    fj1Var.setOnAnimationEndListener(new ui6(fk6Var, (byte) 2));
                    fj1Var.d();
                    return;
                }
                fj1Var.setAnimation(l79Var4);
                l79Var4.J(0, false, false);
                fk6Var.M = true;
                return;
            case 27:
                ((d57) obj).s = null;
                return;
            case 28:
                ((ly0) obj).dismiss();
                return;
            default:
                ((jcb) obj).run();
                return;
        }
    }
}
