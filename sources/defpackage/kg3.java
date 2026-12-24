package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;
public final class kg3 implements Runnable {
    public final byte a;
    public final Object b;

    public kg3(ak3 ak3Var, zj3 zj3Var) {
        this.a = (byte) 2;
        this.b = ak3Var;
    }

    @Override
    public final void run() {
        x7b x7bVar;
        ke4 ke4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hg3) obj).c(null);
                return;
            case 1:
                kj3 kj3Var = (kj3) obj;
                if (kj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (x7bVar = kj3Var.i) != null && x7bVar.b && (ke4Var = kj3Var.a) != null) {
                    ke4Var.h.c(10, null).b();
                    return;
                }
                return;
            case 2:
                ((ak3) obj).h.W();
                return;
            case 3:
                ((d1d) obj).f0();
                return;
            case 4:
                ((ek3) obj).i.m0();
                return;
            case 5:
                i01[] i01VarArr = (i01[]) obj;
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                    i01VarArr[0] = null;
                    return;
                }
                return;
            case 6:
                ix3 q = ix3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new ex3(q, (byte) 0));
                return;
            case 7:
                ((fr3) obj).updateColors();
                return;
            case 8:
                ((duc) obj).updateColors();
                return;
            case 9:
                ((o9) obj).updateColors();
                return;
            case 10:
                ((gq3) ((bl2) obj).b).j0.setAlpha(1.0f);
                return;
            case 11:
                Bundle bundle = new Bundle();
                gq3 gq3Var = ((rp3) obj).a;
                bundle.putLong("user_id", hwc.h(gq3.M0(gq3Var)).e());
                bundle.putBoolean("my_profile", true);
                gq3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 12:
                gq3 gq3Var2 = ((up3) obj).L0;
                gq3Var2.showDialog(new z19((e) gq3Var2, 9, true));
                gq3Var2.D0.setIsEditing(false);
                gq3Var2.l5(false);
                return;
            case 13:
                gq3 gq3Var3 = ((xp3) obj).b;
                gq3Var3.D0.setIsEditing(true);
                gq3Var3.l5(true);
                return;
            case 14:
                hq3 hq3Var = (hq3) obj;
                fp0 fp0Var = hq3Var.a;
                fp0Var.a(!fp0Var.f, true);
                cn.h3(hq3Var.f, 3000L);
                return;
            case 15:
                ((nfa) obj).W(false);
                return;
            case 16:
                lfa lfaVar = (lfa) obj;
                mp4 mp4Var = lfaVar.E0;
                if (mp4Var != null) {
                    ((mn3) mp4Var).h(false, null, lfaVar.C0, lfaVar.D0);
                    return;
                }
                return;
            case 17:
                es3 es3Var = (es3) obj;
                es3Var.c = bs3.d;
                es3Var.M.clear();
                int i = es3Var.J0;
                if (i >= 0 && i < es3Var.b()) {
                    es3Var.g(es3Var.J0);
                }
                es3Var.P();
                return;
            case 18:
                ks3 ks3Var = ((is3) obj).d;
                ks3Var.s = false;
                ks3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(ks3Var);
                ks3Var.J = 0L;
                nfd nfdVar = (nfd) ks3Var;
                ofd ofdVar = nfdVar.P;
                if (ofdVar.d == nfdVar) {
                    ofdVar.h();
                    return;
                }
                return;
            case 19:
                ((ms3) obj).d(null, null);
                return;
            case 20:
                cn.I3((w02) obj);
                return;
            case 21:
                ((sx3) obj).a(false);
                return;
            case 22:
                ((d04) obj).a();
                return;
            case 23:
                cn.x1(((ina) obj).b.getEditText());
                return;
            case 24:
                ((g14) obj).e();
                return;
            case 25:
                ((o14) obj).removeSelfFromStack();
                return;
            case 26:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 27:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            case 28:
                EglRenderer.h((EglRenderer) obj);
                return;
            default:
                ((EglBase.EglConnection) obj).release();
                return;
        }
    }

    public kg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
