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
        ox0 ox0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                return;
            case 1:
                ((ef) obj).O = null;
                return;
            case 2:
                cn.x1((ik) obj);
                return;
            case 3:
                ((vo1) obj).run();
                return;
            case 4:
                cn.x1((dl) obj);
                return;
            case 5:
                ((gr0) obj).a.G0(false);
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
                ly0 ly0Var = ((ux0) obj).e.U;
                if (ly0Var != null && (ox0Var = ly0Var.c) != null) {
                    ox0Var.z();
                    return;
                }
                return;
            case 8:
                ox0 ox0Var2 = ((cy0) obj).b.e.U.c;
                if (ox0Var2 != null) {
                    ox0Var2.z();
                    return;
                }
                return;
            case 9:
                cn.x1((i71) obj);
                return;
            case 10:
                ((jd1) obj).k1.onFragmentDestroy();
                return;
            case 11:
                jl1 jl1Var = (jl1) obj;
                boolean g = jl1Var.w.g();
                vi9 vi9Var = jl1Var.N;
                if (!g) {
                    vi9Var.L(86);
                    jl1Var.h.d();
                    return;
                }
                vi9Var.J(0, false, false);
                return;
            case 12:
                dg2 dg2Var = (dg2) obj;
                if (dg2Var != null) {
                    dg2Var.u3(-1);
                    return;
                }
                return;
            case 13:
                u51 u51Var = ((u51[]) obj)[0];
                if (u51Var != null) {
                    u51Var.b();
                    return;
                }
                return;
            case 14:
                y42 y42Var = (y42) obj;
                y42Var.G4 = false;
                if (y42Var.H4 == dialogInterface) {
                    y42Var.H4 = null;
                    return;
                }
                return;
            case 15:
                r72 r72Var = (r72) obj;
                r72Var.h1 = null;
                r72Var.k0.post(new g72(r72Var, (byte) 3));
                return;
            case 16:
                ta2 ta2Var = (ta2) obj;
                if (ta2Var.A1 == dialogInterface) {
                    ta2Var.A1 = null;
                    return;
                }
                return;
            case 17:
                ((ob2) obj).o0 = null;
                return;
            case 18:
                id2 id2Var = (id2) obj;
                boolean g2 = id2Var.s.g();
                vi9 vi9Var2 = id2Var.W0;
                if (!g2) {
                    vi9Var2.L(86);
                    id2Var.g0.e.d();
                    return;
                }
                vi9Var2.J(0, false, false);
                return;
            case 19:
                r04 r04Var = (r04) obj;
                r04Var.f2 = null;
                r04Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                cn.x1((zf4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                oh5 oh5Var = (oh5) obj;
                if (!oh5Var.e) {
                    oh5Var.e = true;
                    l53 l53Var = oh5Var.h;
                    if (l53Var != null) {
                        l53Var.run();
                    }
                    if (!oh5Var.f) {
                        oh5Var.f = true;
                        oh5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                fp5 fp5Var = (fp5) obj;
                boolean g3 = fp5Var.P.g();
                vi9 vi9Var3 = fp5Var.T;
                if (!g3) {
                    vi9Var3.L(86);
                    fp5Var.f.d();
                    return;
                }
                vi9Var3.J(0, false, false);
                return;
            case 25:
                ph6 ph6Var = (ph6) obj;
                ph6Var.Z1 = false;
                ph6Var.r2.h0 = true;
                ph6Var.y2.invalidate();
                ph6Var.r2.invalidate();
                return;
            case 26:
                nt6 nt6Var = (nt6) obj;
                vi9 vi9Var4 = nt6Var.O;
                boolean g4 = nt6Var.R.g();
                fl1 fl1Var = nt6Var.n;
                if (!g4) {
                    fl1Var.setAnimation(vi9Var4);
                    vi9Var4.L(86);
                    fl1Var.setOnAnimationEndListener(new zr6(nt6Var, (byte) 2));
                    fl1Var.d();
                    return;
                }
                fl1Var.setAnimation(vi9Var4);
                vi9Var4.J(0, false, false);
                nt6Var.Q = true;
                return;
            case 27:
                ((be7) obj).s = null;
                return;
            case 28:
                ((h01) obj).dismiss();
                return;
            default:
                ((gab) obj).run();
                return;
        }
    }
}
