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
        aw0 aw0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                return;
            case 1:
                ((bf) obj).O = null;
                return;
            case 2:
                pm.x1((zj) obj);
                return;
            case 3:
                ((om1) obj).run();
                return;
            case 4:
                pm.x1((rk) obj);
                return;
            case 5:
                ((zp0) ((ke) obj).b).F0(false);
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
                ww0 ww0Var = ((gw0) obj).e.U;
                if (ww0Var != null && (aw0Var = ww0Var.c) != null) {
                    aw0Var.Y();
                    return;
                }
                return;
            case 8:
                aw0 aw0Var2 = ((ow0) obj).b.e.U.c;
                if (aw0Var2 != null) {
                    aw0Var2.Y();
                    return;
                }
                return;
            case 9:
                pm.x1((q51) obj);
                return;
            case 10:
                ((ib1) ((jb1) obj).l1).onFragmentDestroy();
                return;
            case 11:
                ej1 ej1Var = (ej1) obj;
                boolean g = ej1Var.w.g();
                a79 a79Var = ej1Var.N;
                if (!g) {
                    a79Var.L(86);
                    ej1Var.h.d();
                    return;
                }
                a79Var.J(0, false, false);
                return;
            case 12:
                hc2 hc2Var = (hc2) obj;
                if (hc2Var != null) {
                    hc2Var.x3(-1);
                    return;
                }
                return;
            case 13:
                c41 c41Var = ((c41[]) obj)[0];
                if (c41Var != null) {
                    c41Var.b();
                    return;
                }
                return;
            case 14:
                s12 s12Var = (s12) obj;
                s12Var.G4 = false;
                if (s12Var.H4 == dialogInterface) {
                    s12Var.H4 = null;
                    return;
                }
                return;
            case 15:
                j42 j42Var = (j42) obj;
                j42Var.h1 = null;
                j42Var.k0.post(new c42(j42Var, (byte) 4));
                return;
            case 16:
                i72 i72Var = (i72) obj;
                if (i72Var.A1 == dialogInterface) {
                    i72Var.A1 = null;
                    return;
                }
                return;
            case 17:
                ((b82) obj).o0 = null;
                return;
            case 18:
                u92 u92Var = (u92) obj;
                boolean g2 = u92Var.s.g();
                a79 a79Var2 = u92Var.W0;
                if (!g2) {
                    a79Var2.L(86);
                    u92Var.g0.e.d();
                    return;
                }
                a79Var2.J(0, false, false);
                return;
            case 19:
                xv3 xv3Var = (xv3) obj;
                xv3Var.f2 = null;
                xv3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                pm.x1((ea4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                na5 na5Var = (na5) obj;
                if (!na5Var.e) {
                    na5Var.e = true;
                    w03 w03Var = na5Var.h;
                    if (w03Var != null) {
                        w03Var.run();
                    }
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                qg5 qg5Var = (qg5) obj;
                boolean g3 = qg5Var.P.g();
                a79 a79Var3 = qg5Var.T;
                if (!g3) {
                    a79Var3.L(86);
                    qg5Var.f.d();
                    return;
                }
                a79Var3.J(0, false, false);
                return;
            case 25:
                z76 z76Var = (z76) obj;
                z76Var.Z1 = false;
                z76Var.r2.h0 = true;
                z76Var.y2.invalidate();
                z76Var.r2.invalidate();
                return;
            case 26:
                gk6 gk6Var = (gk6) obj;
                a79 a79Var4 = gk6Var.O;
                boolean g4 = gk6Var.R.g();
                aj1 aj1Var = gk6Var.n;
                if (!g4) {
                    aj1Var.setAnimation(a79Var4);
                    a79Var4.L(86);
                    aj1Var.setOnAnimationEndListener(new si6(gk6Var, (byte) 2));
                    aj1Var.d();
                    return;
                }
                aj1Var.setAnimation(a79Var4);
                a79Var4.J(0, false, false);
                gk6Var.Q = true;
                return;
            case 27:
                ((i47) obj).s = null;
                return;
            case 28:
                ((sy0) obj).dismiss();
                return;
            default:
                ((jva) obj).run();
                return;
        }
    }
}
