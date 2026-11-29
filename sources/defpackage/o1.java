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
        uv0 uv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                return;
            case 1:
                ((ie) obj).L = null;
                return;
            case 2:
                hm.t1((nj) obj);
                return;
            case 3:
                ((hn1) obj).run();
                return;
            case 4:
                hm.t1((ik) obj);
                return;
            case 5:
                ((ip0) obj).a.y0(false);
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
                qw0 qw0Var = ((aw0) obj).e.R;
                if (qw0Var != null && (uv0Var = qw0Var.c) != null) {
                    uv0Var.z();
                    return;
                }
                return;
            case 8:
                uv0 uv0Var2 = ((iw0) obj).b.e.R.c;
                if (uv0Var2 != null) {
                    uv0Var2.z();
                    return;
                }
                return;
            case 9:
                hm.t1((k51) obj);
                return;
            case 10:
                ((jb1) obj).l1.onFragmentDestroy();
                return;
            case 11:
                gj1 gj1Var = (gj1) obj;
                boolean g = gj1Var.x.g();
                q49 q49Var = gj1Var.L;
                if (!g) {
                    q49Var.K(86);
                    gj1Var.n.d();
                    return;
                }
                q49Var.I(0, false, false);
                return;
            case 12:
                bd2 bd2Var = (bd2) obj;
                if (bd2Var != null) {
                    bd2Var.i3(-1);
                    return;
                }
                return;
            case 13:
                v31 v31Var = ((v31[]) obj)[0];
                if (v31Var != null) {
                    v31Var.b();
                    return;
                }
                return;
            case 14:
                ((o22) obj).z4 = false;
                return;
            case 15:
                i52 i52Var = (i52) obj;
                i52Var.U0 = null;
                i52Var.T.post(new b52(i52Var, (byte) 2));
                return;
            case 16:
                ((y82) obj).P = null;
                return;
            case 17:
                ja2 ja2Var = (ja2) obj;
                boolean g2 = ja2Var.s.g();
                q49 q49Var2 = ja2Var.S0;
                if (!g2) {
                    q49Var2.K(86);
                    ja2Var.c0.e.d();
                    return;
                }
                q49Var2.I(0, false, false);
                return;
            case 18:
                gv3 gv3Var = (gv3) obj;
                gv3Var.c2 = null;
                gv3Var.requestFocus();
                return;
            case 19:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                return;
            case 20:
                hm.t1((p94) obj);
                return;
            case 21:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                return;
            case 22:
                f75 f75Var = (f75) obj;
                if (!f75Var.e) {
                    f75Var.e = true;
                    om3 om3Var = f75Var.h;
                    if (om3Var != null) {
                        om3Var.run();
                    }
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.c();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                re5 re5Var = (re5) obj;
                boolean g3 = re5Var.O.g();
                q49 q49Var3 = re5Var.S;
                if (!g3) {
                    q49Var3.K(86);
                    re5Var.f.d();
                    return;
                }
                q49Var3.I(0, false, false);
                return;
            case 24:
                j66 j66Var = (j66) obj;
                j66Var.a2 = false;
                j66Var.s2.e0 = true;
                j66Var.z2.invalidate();
                j66Var.s2.invalidate();
                return;
            case 25:
                di6 di6Var = (di6) obj;
                q49 q49Var4 = di6Var.K;
                boolean g4 = di6Var.N.g();
                dj1 dj1Var = di6Var.n;
                if (!g4) {
                    dj1Var.setAnimation(q49Var4);
                    q49Var4.K(86);
                    dj1Var.setOnAnimationEndListener(new rg6(di6Var, (byte) 2));
                    dj1Var.d();
                    return;
                }
                dj1Var.setAnimation(q49Var4);
                q49Var4.I(0, false, false);
                di6Var.M = true;
                return;
            case 26:
                ((c37) obj).s = null;
                return;
            case 27:
                ((my0) obj).dismiss();
                return;
            case 28:
                ((bab) obj).run();
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                return;
        }
    }
}
