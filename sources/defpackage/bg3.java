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
public final class bg3 implements Runnable {
    public final byte a;
    public final Object b;

    public bg3(rj3 rj3Var, qj3 qj3Var) {
        this.a = (byte) 3;
        this.b = rj3Var;
    }

    @Override
    public final void run() {
        q7b q7bVar;
        de4 de4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cg3 cg3Var = (cg3) obj;
                if (!cg3Var.c) {
                    zx3 zx3Var = cg3Var.b;
                    if (zx3Var != null) {
                        zx3Var.c(cg3Var.a);
                    }
                    cg3Var.d.y.remove(cg3Var);
                    cg3Var.c = true;
                    return;
                }
                return;
            case 1:
                ((zf3) obj).c(null);
                return;
            case 2:
                bj3 bj3Var = (bj3) obj;
                if (bj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (q7bVar = bj3Var.i) != null && q7bVar.b && (de4Var = bj3Var.a) != null) {
                    de4Var.h.c(10, null).b();
                    return;
                }
                return;
            case 3:
                ((rj3) obj).h.i0();
                return;
            case 4:
                ((ike) obj).q0();
                return;
            case 5:
                ((vj3) obj).i.u0();
                return;
            case 6:
                d01[] d01VarArr = (d01[]) obj;
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                    return;
                }
                return;
            case 7:
                cx3 q = cx3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new yw3(q, (byte) 0));
                return;
            case 8:
                ((yq3) obj).updateColors();
                return;
            case 9:
                ((hde) obj).updateColors();
                return;
            case 10:
                ((o9) obj).updateColors();
                return;
            case 11:
                ((zp3) ((sk2) obj).b).j0.setAlpha(1.0f);
                return;
            case 12:
                Bundle bundle = new Bundle();
                zp3 zp3Var = ((kp3) obj).a;
                bundle.putLong("user_id", mfe.h(zp3.M0(zp3Var)).e());
                bundle.putBoolean("my_profile", true);
                zp3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 13:
                zp3 zp3Var2 = ((np3) obj).L0;
                zp3Var2.showDialog(new w19((e) zp3Var2, 9, true));
                zp3Var2.D0.setIsEditing(false);
                zp3Var2.l5(false);
                return;
            case 14:
                zp3 zp3Var3 = ((qp3) obj).b;
                zp3Var3.D0.setIsEditing(true);
                zp3Var3.l5(true);
                return;
            case 15:
                aq3 aq3Var = (aq3) obj;
                bp0 bp0Var = aq3Var.a;
                bp0Var.a(!bp0Var.f, true);
                an.i3(aq3Var.f, 3000L);
                return;
            case 16:
                ((ffa) obj).W(false);
                return;
            case 17:
                es3 es3Var = ((cs3) obj).d;
                es3Var.s = false;
                es3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(es3Var);
                es3Var.J = 0L;
                uye uyeVar = (uye) es3Var;
                vye vyeVar = uyeVar.P;
                if (vyeVar.d == uyeVar) {
                    vyeVar.h();
                    return;
                }
                return;
            case 18:
                ((gs3) obj).d(null, null);
                return;
            case 19:
                an.J3((p02) obj);
                return;
            case 20:
                ((mx3) obj).a(false);
                return;
            case 21:
                ((xz3) obj).a();
                return;
            case 22:
                an.x1(((ana) obj).b.getEditText());
                return;
            case 23:
                ((b14) obj).e();
                return;
            case 24:
                ((j14) obj).removeSelfFromStack();
                return;
            case 25:
                EglBase10Impl.EglConnection.b((EglBase10Impl.EglConnection) obj);
                return;
            case 26:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            case 27:
                EglRenderer.h((EglRenderer) obj);
                return;
            case 28:
                ((EglBase.EglConnection) obj).release();
                return;
            default:
                g31.u(((i24) ((pw) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }

    public bg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
