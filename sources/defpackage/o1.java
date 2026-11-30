package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.PhotoViewer;
public final class o1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        uu0 uu0Var;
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
                ((jm1) obj).run();
                return;
            case 4:
                gl.u1((hj) obj);
                return;
            case 5:
                ((io0) obj).a.x0(false);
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
                rv0 rv0Var = ((av0) obj).e.R;
                if (rv0Var != null && (uu0Var = rv0Var.c) != null) {
                    uu0Var.z();
                    return;
                }
                return;
            case 8:
                uu0 uu0Var2 = ((jv0) obj).b.e.R.c;
                if (uu0Var2 != null) {
                    uu0Var2.z();
                    return;
                }
                return;
            case 9:
                gl.u1((l41) obj);
                return;
            case 10:
                ((ja1) obj).l1.onFragmentDestroy();
                return;
            case 11:
                ii1 ii1Var = (ii1) obj;
                boolean g = ii1Var.x.g();
                j49 j49Var = ii1Var.L;
                if (!g) {
                    j49Var.K(86);
                    ii1Var.n.d();
                    return;
                }
                j49Var.I(0, false, false);
                return;
            case 12:
                ec2 ec2Var = (ec2) obj;
                if (ec2Var != null) {
                    ec2Var.i3(-1);
                    return;
                }
                return;
            case 13:
                w21 w21Var = ((w21[]) obj)[0];
                if (w21Var != null) {
                    w21Var.b();
                    return;
                }
                return;
            case 14:
                ((s12) obj).z4 = false;
                return;
            case 15:
                m42 m42Var = (m42) obj;
                m42Var.U0 = null;
                m42Var.T.post(new f42(m42Var, (byte) 2));
                return;
            case 16:
                ((b82) obj).P = null;
                return;
            case 17:
                m92 m92Var = (m92) obj;
                boolean g2 = m92Var.s.g();
                j49 j49Var2 = m92Var.S0;
                if (!g2) {
                    j49Var2.K(86);
                    m92Var.c0.e.d();
                    return;
                }
                j49Var2.I(0, false, false);
                return;
            case 18:
                hu3 hu3Var = (hu3) obj;
                hu3Var.c2 = null;
                hu3Var.requestFocus();
                return;
            case 19:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 20:
                gl.u1((v84) obj);
                return;
            case 21:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 22:
                k65 k65Var = (k65) obj;
                if (!k65Var.e) {
                    k65Var.e = true;
                    rl3 rl3Var = k65Var.h;
                    if (rl3Var != null) {
                        rl3Var.run();
                    }
                    if (!k65Var.f) {
                        k65Var.f = true;
                        k65Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                vd5 vd5Var = (vd5) obj;
                boolean g3 = vd5Var.O.g();
                j49 j49Var3 = vd5Var.S;
                if (!g3) {
                    j49Var3.K(86);
                    vd5Var.f.d();
                    return;
                }
                j49Var3.I(0, false, false);
                return;
            case 24:
                o56 o56Var = (o56) obj;
                o56Var.a2 = false;
                o56Var.s2.e0 = true;
                o56Var.z2.invalidate();
                o56Var.s2.invalidate();
                return;
            case 25:
                hh6 hh6Var = (hh6) obj;
                j49 j49Var4 = hh6Var.K;
                boolean g4 = hh6Var.N.g();
                fi1 fi1Var = hh6Var.n;
                if (!g4) {
                    fi1Var.setAnimation(j49Var4);
                    j49Var4.K(86);
                    fi1Var.setOnAnimationEndListener(new wf6(hh6Var, (byte) 2));
                    fi1Var.d();
                    return;
                }
                fi1Var.setAnimation(j49Var4);
                j49Var4.I(0, false, false);
                hh6Var.M = true;
                return;
            case 26:
                ((i27) obj).s = null;
                return;
            case 27:
                ((nx0) obj).dismiss();
                return;
            case 28:
                ((epa) obj).run();
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.d9;
                ((PhotoViewer) obj).Q1 = null;
                return;
        }
    }
}
