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
        sv0 sv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                return;
            case 1:
                ((pd) obj).L = null;
                return;
            case 2:
                ol.u1((ui) obj);
                return;
            case 3:
                ((in1) obj).run();
                return;
            case 4:
                ol.u1((pj) obj);
                return;
            case 5:
                ((fp0) obj).a.y0(false);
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
                ow0 ow0Var = ((yv0) obj).e.R;
                if (ow0Var != null && (sv0Var = ow0Var.c) != null) {
                    sv0Var.z();
                    return;
                }
                return;
            case 8:
                sv0 sv0Var2 = ((gw0) obj).b.e.R.c;
                if (sv0Var2 != null) {
                    sv0Var2.z();
                    return;
                }
                return;
            case 9:
                ol.u1((i51) obj);
                return;
            case 10:
                ((hb1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                hj1 hj1Var = (hj1) obj;
                boolean g = hj1Var.x.g();
                k79 k79Var = hj1Var.L;
                if (!g) {
                    k79Var.L(86);
                    hj1Var.n.d();
                    return;
                }
                k79Var.J(0, false, false);
                return;
            case 12:
                ld2 ld2Var = (ld2) obj;
                if (ld2Var != null) {
                    ld2Var.i3(-1);
                    return;
                }
                return;
            case 13:
                t31 t31Var = ((t31[]) obj)[0];
                if (t31Var != null) {
                    t31Var.b();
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
                k79 k79Var2 = ua2Var.S0;
                if (!g2) {
                    k79Var2.L(86);
                    ua2Var.c0.e.d();
                    return;
                }
                k79Var2.J(0, false, false);
                return;
            case 19:
                zv3 zv3Var = (zv3) obj;
                zv3Var.c2 = null;
                zv3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                ol.u1((ma4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                e95 e95Var = (e95) obj;
                if (!e95Var.e) {
                    e95Var.e = true;
                    en3 en3Var = e95Var.h;
                    if (en3Var != null) {
                        en3Var.run();
                    }
                    if (!e95Var.f) {
                        e95Var.f = true;
                        e95Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                rg5 rg5Var = (rg5) obj;
                boolean g3 = rg5Var.O.g();
                k79 k79Var3 = rg5Var.S;
                if (!g3) {
                    k79Var3.L(86);
                    rg5Var.f.d();
                    return;
                }
                k79Var3.J(0, false, false);
                return;
            case 25:
                i86 i86Var = (i86) obj;
                i86Var.W1 = false;
                i86Var.o2.e0 = true;
                i86Var.v2.invalidate();
                i86Var.o2.invalidate();
                return;
            case 26:
                dk6 dk6Var = (dk6) obj;
                k79 k79Var4 = dk6Var.K;
                boolean g4 = dk6Var.N.g();
                ej1 ej1Var = dk6Var.n;
                if (!g4) {
                    ej1Var.setAnimation(k79Var4);
                    k79Var4.L(86);
                    ej1Var.setOnAnimationEndListener(new si6(dk6Var, (byte) 2));
                    ej1Var.d();
                    return;
                }
                ej1Var.setAnimation(k79Var4);
                k79Var4.J(0, false, false);
                dk6Var.M = true;
                return;
            case 27:
                ((b57) obj).s = null;
                return;
            case 28:
                ((ky0) obj).dismiss();
                return;
            default:
                ((ncb) obj).run();
                return;
        }
    }
}
