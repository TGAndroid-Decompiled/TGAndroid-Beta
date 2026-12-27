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
        kx0 kx0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                return;
            case 1:
                ((df) obj).O = null;
                return;
            case 2:
                an.x1((hk) obj);
                return;
            case 3:
                ((ro1) obj).run();
                return;
            case 4:
                an.x1((cl) obj);
                return;
            case 5:
                ((cr0) obj).a.G0(false);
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
                hy0 hy0Var = ((qx0) obj).e.U;
                if (hy0Var != null && (kx0Var = hy0Var.c) != null) {
                    kx0Var.z();
                    return;
                }
                return;
            case 8:
                kx0 kx0Var2 = ((yx0) obj).b.e.U.c;
                if (kx0Var2 != null) {
                    kx0Var2.z();
                    return;
                }
                return;
            case 9:
                an.x1((e71) obj);
                return;
            case 10:
                ((fd1) obj).k1.onFragmentDestroy();
                return;
            case 11:
                fl1 fl1Var = (fl1) obj;
                boolean g = fl1Var.w.g();
                qj9 qj9Var = fl1Var.N;
                if (!g) {
                    qj9Var.L(86);
                    fl1Var.h.d();
                    return;
                }
                qj9Var.J(0, false, false);
                return;
            case 12:
                wf2 wf2Var = (wf2) obj;
                if (wf2Var != null) {
                    wf2Var.v3(-1);
                    return;
                }
                return;
            case 13:
                q51 q51Var = ((q51[]) obj)[0];
                if (q51Var != null) {
                    q51Var.b();
                    return;
                }
                return;
            case 14:
                t42 t42Var = (t42) obj;
                t42Var.G4 = false;
                if (t42Var.H4 == dialogInterface) {
                    t42Var.H4 = null;
                    return;
                }
                return;
            case 15:
                m72 m72Var = (m72) obj;
                m72Var.h1 = null;
                m72Var.k0.post(new b72(m72Var, (byte) 3));
                return;
            case 16:
                oa2 oa2Var = (oa2) obj;
                if (oa2Var.A1 == dialogInterface) {
                    oa2Var.A1 = null;
                    return;
                }
                return;
            case 17:
                ((ib2) obj).o0 = null;
                return;
            case 18:
                cd2 cd2Var = (cd2) obj;
                boolean g2 = cd2Var.s.g();
                qj9 qj9Var2 = cd2Var.W0;
                if (!g2) {
                    qj9Var2.L(86);
                    cd2Var.g0.e.d();
                    return;
                }
                qj9Var2.J(0, false, false);
                return;
            case 19:
                o04 o04Var = (o04) obj;
                o04Var.f2 = null;
                o04Var.requestFocus();
                return;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 21:
                an.x1((uf4) obj);
                return;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                return;
            case 23:
                jh5 jh5Var = (jh5) obj;
                if (!jh5Var.e) {
                    jh5Var.e = true;
                    f53 f53Var = jh5Var.h;
                    if (f53Var != null) {
                        f53Var.run();
                    }
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ap5 ap5Var = (ap5) obj;
                boolean g3 = ap5Var.P.g();
                qj9 qj9Var3 = ap5Var.T;
                if (!g3) {
                    qj9Var3.L(86);
                    ap5Var.f.d();
                    return;
                }
                qj9Var3.J(0, false, false);
                return;
            case 25:
                kh6 kh6Var = (kh6) obj;
                kh6Var.Z1 = false;
                kh6Var.r2.h0 = true;
                kh6Var.y2.invalidate();
                kh6Var.r2.invalidate();
                return;
            case 26:
                jt6 jt6Var = (jt6) obj;
                qj9 qj9Var4 = jt6Var.O;
                boolean g4 = jt6Var.R.g();
                bl1 bl1Var = jt6Var.n;
                if (!g4) {
                    bl1Var.setAnimation(qj9Var4);
                    qj9Var4.L(86);
                    bl1Var.setOnAnimationEndListener(new vr6(jt6Var, (byte) 2));
                    bl1Var.d();
                    return;
                }
                bl1Var.setAnimation(qj9Var4);
                qj9Var4.J(0, false, false);
                jt6Var.Q = true;
                return;
            case 27:
                ((ie7) obj).s = null;
                return;
            case 28:
                ((d01) obj).dismiss();
                return;
            default:
                ((tcb) obj).run();
                return;
        }
    }
}
