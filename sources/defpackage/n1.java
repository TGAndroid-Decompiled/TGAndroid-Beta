package defpackage;

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
public final class n1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public n1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        lw0 lw0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                return;
            case 1:
                ((ze) obj).O = null;
                return;
            case 2:
                nm.x1((xj) obj);
                return;
            case 3:
                ((hn1) obj).run();
                return;
            case 4:
                nm.x1((pk) obj);
                return;
            case 5:
                ((hq0) ((ie) obj).b).G0(false);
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
                hx0 hx0Var = ((rw0) obj).e.U;
                if (hx0Var != null && (lw0Var = hx0Var.c) != null) {
                    lw0Var.y0();
                    return;
                }
                return;
            case 8:
                lw0 lw0Var2 = ((zw0) obj).b.e.U.c;
                if (lw0Var2 != null) {
                    lw0Var2.y0();
                    return;
                }
                return;
            case 9:
                nm.x1((c61) obj);
                return;
            case 10:
                ((yb1) obj).k1.onFragmentDestroy();
                return;
            case 11:
                vj1 vj1Var = (vj1) obj;
                boolean g = vj1Var.w.g();
                ic9 ic9Var = vj1Var.N;
                if (!g) {
                    ic9Var.L(86);
                    vj1Var.h.d();
                    return;
                }
                ic9Var.J(0, false, false);
                return;
            case 12:
                pd2 pd2Var = (pd2) obj;
                if (pd2Var != null) {
                    pd2Var.x3(-1);
                    return;
                }
                return;
            case 13:
                o41 o41Var = ((o41[]) obj)[0];
                if (o41Var != null) {
                    o41Var.b();
                    return;
                }
                return;
            case 14:
                w22 w22Var = (w22) obj;
                w22Var.G4 = false;
                if (w22Var.H4 == dialogInterface) {
                    w22Var.H4 = null;
                    return;
                }
                return;
            case 15:
                n52 n52Var = (n52) obj;
                n52Var.h1 = null;
                n52Var.k0.post(new g52(n52Var, (byte) 4));
                return;
            case 16:
                p82 p82Var = (p82) obj;
                if (p82Var.A1 == dialogInterface) {
                    p82Var.A1 = null;
                    return;
                }
                return;
            case 17:
                ((i92) obj).o0 = null;
                return;
            case 18:
                bb2 bb2Var = (bb2) obj;
                boolean g2 = bb2Var.s.g();
                ic9 ic9Var2 = bb2Var.W0;
                if (!g2) {
                    ic9Var2.L(86);
                    bb2Var.g0.e.d();
                    return;
                }
                ic9Var2.J(0, false, false);
                return;
            case 19:
                ox3 ox3Var = (ox3) obj;
                ox3Var.f2 = null;
                ox3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                nm.x1((fc4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                hd5 hd5Var = (hd5) obj;
                if (!hd5Var.e) {
                    hd5Var.e = true;
                    l23 l23Var = hd5Var.h;
                    if (l23Var != null) {
                        l23Var.run();
                    }
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        hd5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                pj5 pj5Var = (pj5) obj;
                boolean g3 = pj5Var.P.g();
                ic9 ic9Var3 = pj5Var.T;
                if (!g3) {
                    ic9Var3.L(86);
                    pj5Var.f.d();
                    return;
                }
                ic9Var3.J(0, false, false);
                return;
            case 25:
                kb6 kb6Var = (kb6) obj;
                kb6Var.Z1 = false;
                kb6Var.r2.h0 = true;
                kb6Var.y2.invalidate();
                kb6Var.r2.invalidate();
                return;
            case 26:
                xn6 xn6Var = (xn6) obj;
                ic9 ic9Var4 = xn6Var.O;
                boolean g4 = xn6Var.R.g();
                rj1 rj1Var = xn6Var.n;
                if (!g4) {
                    rj1Var.setAnimation(ic9Var4);
                    ic9Var4.L(86);
                    rj1Var.setOnAnimationEndListener(new jm6(xn6Var, (byte) 2));
                    rj1Var.d();
                    return;
                }
                rj1Var.setAnimation(ic9Var4);
                ic9Var4.J(0, false, false);
                xn6Var.Q = true;
                return;
            case 27:
                ((q87) obj).s = null;
                return;
            case 28:
                ((dz0) obj).dismiss();
                return;
            default:
                ((qwa) obj).run();
                return;
        }
    }
}
