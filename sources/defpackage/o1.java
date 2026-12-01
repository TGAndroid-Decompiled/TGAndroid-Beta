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
        gv0 gv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                return;
            case 1:
                ((hd) obj).L = null;
                return;
            case 2:
                gl.u1((mi) obj);
                return;
            case 3:
                ((vm1) obj).run();
                return;
            case 4:
                gl.u1((hj) obj);
                return;
            case 5:
                ((to0) obj).a.x0(false);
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
                cw0 cw0Var = ((mv0) obj).e.R;
                if (cw0Var != null && (gv0Var = cw0Var.c) != null) {
                    gv0Var.z();
                    return;
                }
                return;
            case 8:
                gv0 gv0Var2 = ((uv0) obj).b.e.R.c;
                if (gv0Var2 != null) {
                    gv0Var2.z();
                    return;
                }
                return;
            case 9:
                gl.u1((w41) obj);
                return;
            case 10:
                ((va1) obj).h1.onFragmentDestroy();
                return;
            case 11:
                ui1 ui1Var = (ui1) obj;
                boolean g = ui1Var.x.g();
                o69 o69Var = ui1Var.L;
                if (!g) {
                    o69Var.K(86);
                    ui1Var.n.d();
                    return;
                }
                o69Var.I(0, false, false);
                return;
            case 12:
                yc2 yc2Var = (yc2) obj;
                if (yc2Var != null) {
                    yc2Var.i3(-1);
                    return;
                }
                return;
            case 13:
                h31 h31Var = ((h31[]) obj)[0];
                if (h31Var != null) {
                    h31Var.b();
                    return;
                }
                return;
            case 14:
                j22 j22Var = (j22) obj;
                j22Var.D4 = false;
                if (j22Var.E4 == dialogInterface) {
                    j22Var.E4 = null;
                    return;
                }
                return;
            case 15:
                c52 c52Var = (c52) obj;
                c52Var.e1 = null;
                c52Var.h0.post(new r42(c52Var, (byte) 3));
                return;
            case 16:
                b82 b82Var = (b82) obj;
                if (b82Var.x1 == dialogInterface) {
                    b82Var.x1 = null;
                    return;
                }
                return;
            case 17:
                ((w82) obj).l0 = null;
                return;
            case 18:
                ha2 ha2Var = (ha2) obj;
                boolean g2 = ha2Var.s.g();
                o69 o69Var2 = ha2Var.S0;
                if (!g2) {
                    o69Var2.K(86);
                    ha2Var.c0.e.d();
                    return;
                }
                o69Var2.I(0, false, false);
                return;
            case 19:
                fv3 fv3Var = (fv3) obj;
                fv3Var.c2 = null;
                fv3Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                gl.u1((s94) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                k85 k85Var = (k85) obj;
                if (!k85Var.e) {
                    k85Var.e = true;
                    lm3 lm3Var = k85Var.h;
                    if (lm3Var != null) {
                        lm3Var.run();
                    }
                    if (!k85Var.f) {
                        k85Var.f = true;
                        k85Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                xf5 xf5Var = (xf5) obj;
                boolean g3 = xf5Var.O.g();
                o69 o69Var3 = xf5Var.S;
                if (!g3) {
                    o69Var3.K(86);
                    xf5Var.f.d();
                    return;
                }
                o69Var3.I(0, false, false);
                return;
            case 25:
                o76 o76Var = (o76) obj;
                o76Var.W1 = false;
                o76Var.o2.e0 = true;
                o76Var.v2.invalidate();
                o76Var.o2.invalidate();
                return;
            case 26:
                jj6 jj6Var = (jj6) obj;
                o69 o69Var4 = jj6Var.K;
                boolean g4 = jj6Var.N.g();
                ri1 ri1Var = jj6Var.n;
                if (!g4) {
                    ri1Var.setAnimation(o69Var4);
                    o69Var4.K(86);
                    ri1Var.setOnAnimationEndListener(new yh6(jj6Var, (byte) 2));
                    ri1Var.d();
                    return;
                }
                ri1Var.setAnimation(o69Var4);
                o69Var4.I(0, false, false);
                jj6Var.M = true;
                return;
            case 27:
                ((i47) obj).s = null;
                return;
            case 28:
                ((yx0) obj).dismiss();
                return;
            default:
                ((lbb) obj).run();
                return;
        }
    }
}
