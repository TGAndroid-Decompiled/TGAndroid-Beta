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
                ((wd) obj).L = null;
                return;
            case 2:
                ul.v1((bj) obj);
                return;
            case 3:
                ((nn1) obj).run();
                return;
            case 4:
                ul.v1((wj) obj);
                return;
            case 5:
                ((lp0) obj).a.y0(false);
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
                uw0 uw0Var = ((ew0) obj).e.R;
                if (uw0Var != null && (yv0Var = uw0Var.c) != null) {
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
                ul.v1((o51) obj);
                return;
            case 10:
                ((nb1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                nj1 nj1Var = (nj1) obj;
                boolean g = nj1Var.x.g();
                d99 d99Var = nj1Var.L;
                if (!g) {
                    d99Var.L(86);
                    nj1Var.n.d();
                    return;
                }
                d99Var.J(0, false, false);
                return;
            case 12:
                qd2 qd2Var = (qd2) obj;
                if (qd2Var != null) {
                    qd2Var.f3(-1);
                    return;
                }
                return;
            case 13:
                z31 z31Var = ((z31[]) obj)[0];
                if (z31Var != null) {
                    z31Var.b();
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
                t82 t82Var = (t82) obj;
                if (t82Var.x1 == dialogInterface) {
                    t82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((o92) obj).l0 = null;
                return;
            case 18:
                za2 za2Var = (za2) obj;
                boolean g2 = za2Var.s.g();
                d99 d99Var2 = za2Var.S0;
                if (!g2) {
                    d99Var2.L(86);
                    za2Var.c0.e.d();
                    return;
                }
                d99Var2.J(0, false, false);
                return;
            case 19:
                fw3 fw3Var = (fw3) obj;
                fw3Var.c2 = null;
                fw3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                ul.v1((qa4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                u95 u95Var = (u95) obj;
                if (!u95Var.e) {
                    u95Var.e = true;
                    kn3 kn3Var = u95Var.h;
                    if (kn3Var != null) {
                        kn3Var.run();
                    }
                    if (!u95Var.f) {
                        u95Var.f = true;
                        u95Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                gh5 gh5Var = (gh5) obj;
                boolean g3 = gh5Var.O.g();
                d99 d99Var3 = gh5Var.S;
                if (!g3) {
                    d99Var3.L(86);
                    gh5Var.f.d();
                    return;
                }
                d99Var3.J(0, false, false);
                return;
            case 25:
                z86 z86Var = (z86) obj;
                z86Var.W1 = false;
                z86Var.o2.e0 = true;
                z86Var.v2.invalidate();
                z86Var.o2.invalidate();
                return;
            case 26:
                uk6 uk6Var = (uk6) obj;
                d99 d99Var4 = uk6Var.K;
                boolean g4 = uk6Var.N.g();
                kj1 kj1Var = uk6Var.n;
                if (!g4) {
                    kj1Var.setAnimation(d99Var4);
                    d99Var4.L(86);
                    kj1Var.setOnAnimationEndListener(new jj6(uk6Var, (byte) 2));
                    kj1Var.d();
                    return;
                }
                kj1Var.setAnimation(d99Var4);
                d99Var4.J(0, false, false);
                uk6Var.M = true;
                return;
            case 27:
                ((t57) obj).s = null;
                return;
            case 28:
                ((qy0) obj).dismiss();
                return;
            default:
                ((rcb) obj).run();
                return;
        }
    }
}
