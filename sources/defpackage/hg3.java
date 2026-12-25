package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;
public final class hg3 implements Runnable {
    public final byte a;
    public final Object b;

    public hg3(yj3 yj3Var, xj3 xj3Var) {
        this.a = (byte) 3;
        this.b = yj3Var;
    }

    @Override
    public final void run() {
        y6b y6bVar;
        ie4 ie4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ig3 ig3Var = (ig3) obj;
                if (!ig3Var.c) {
                    dy3 dy3Var = ig3Var.b;
                    if (dy3Var != null) {
                        dy3Var.c(ig3Var.a);
                    }
                    ig3Var.d.y.remove(ig3Var);
                    ig3Var.c = true;
                    return;
                }
                return;
            case 1:
                ((fg3) obj).c(null);
                return;
            case 2:
                ij3 ij3Var = (ij3) obj;
                if (ij3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (y6bVar = ij3Var.i) != null && y6bVar.b && (ie4Var = ij3Var.a) != null) {
                    ie4Var.h.c(10, null).b();
                    return;
                }
                return;
            case 3:
                ((yj3) obj).h.W();
                return;
            case 4:
                ((rzc) obj).e0();
                return;
            case 5:
                ((ck3) obj).i.l0();
                return;
            case 6:
                h01[] h01VarArr = (h01[]) obj;
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    h01VarArr[0] = null;
                    return;
                }
                return;
            case 7:
                gx3 q = gx3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new cx3(q, (byte) 0));
                return;
            case 8:
                ((dr3) obj).updateColors();
                return;
            case 9:
                ((usc) obj).updateColors();
                return;
            case 10:
                ((o9) obj).updateColors();
                return;
            case 11:
                ((eq3) ((zk2) obj).b).j0.setAlpha(1.0f);
                return;
            case 12:
                Bundle bundle = new Bundle();
                eq3 eq3Var = ((pp3) obj).a;
                bundle.putLong("user_id", yuc.h(eq3.M0(eq3Var)).e());
                bundle.putBoolean("my_profile", true);
                eq3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 13:
                eq3 eq3Var2 = ((sp3) obj).L0;
                eq3Var2.showDialog(new a19((e) eq3Var2, 9, true));
                eq3Var2.D0.setIsEditing(false);
                eq3Var2.l5(false);
                return;
            case 14:
                eq3 eq3Var3 = ((vp3) obj).b;
                eq3Var3.D0.setIsEditing(true);
                eq3Var3.l5(true);
                return;
            case 15:
                fq3 fq3Var = (fq3) obj;
                ep0 ep0Var = fq3Var.a;
                ep0Var.a(!ep0Var.f, true);
                cn.h3(fq3Var.f, 3000L);
                return;
            case 16:
                ((nea) obj).W(false);
                return;
            case 17:
                lea leaVar = (lea) obj;
                kp4 kp4Var = leaVar.E0;
                if (kp4Var != null) {
                    ((kn3) kp4Var).h(false, null, leaVar.C0, leaVar.D0);
                    return;
                }
                return;
            case 18:
                cs3 cs3Var = (cs3) obj;
                cs3Var.c = zr3.d;
                cs3Var.M.clear();
                int i = cs3Var.J0;
                if (i >= 0 && i < cs3Var.b()) {
                    cs3Var.g(cs3Var.J0);
                }
                cs3Var.P();
                return;
            case 19:
                is3 is3Var = ((gs3) obj).d;
                is3Var.s = false;
                is3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(is3Var);
                is3Var.J = 0L;
                ced cedVar = (ced) is3Var;
                ded dedVar = cedVar.P;
                if (dedVar.d == cedVar) {
                    dedVar.h();
                    return;
                }
                return;
            case 20:
                ((ks3) obj).d(null, null);
                return;
            case 21:
                cn.I3((u02) obj);
                return;
            case 22:
                ((qx3) obj).a(false);
                return;
            case 23:
                ((b04) obj).a();
                return;
            case 24:
                cn.x1(((ima) obj).b.getEditText());
                return;
            case 25:
                ((e14) obj).e();
                return;
            case 26:
                ((m14) obj).removeSelfFromStack();
                return;
            case 27:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 28:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            default:
                EglRenderer.h((EglRenderer) obj);
                return;
        }
    }

    public hg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
