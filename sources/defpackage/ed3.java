package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;
public final class ed3 implements Runnable {
    public final byte a;
    public final Object b;

    public ed3(wg3 wg3Var, vg3 vg3Var) {
        this.a = (byte) 3;
        this.b = wg3Var;
    }

    @Override
    public final void run() {
        owa owaVar;
        oa4 oa4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd3 fd3Var = (fd3) obj;
                if (!fd3Var.c) {
                    yu3 yu3Var = fd3Var.b;
                    if (yu3Var != null) {
                        yu3Var.c(fd3Var.a);
                    }
                    fd3Var.d.y.remove(fd3Var);
                    fd3Var.c = true;
                    return;
                }
                return;
            case 1:
                ((cd3) obj).c(null);
                return;
            case 2:
                gg3 gg3Var = (gg3) obj;
                if (gg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (owaVar = gg3Var.i) != null && owaVar.b && (oa4Var = gg3Var.a) != null) {
                    oa4Var.h.c(10, null).b();
                    return;
                }
                return;
            case 3:
                ((wg3) obj).h.o0();
                return;
            case 4:
                ((taf) obj).I0();
                return;
            case 5:
                ((ah3) obj).i.A0();
                return;
            case 6:
                dz0[] dz0VarArr = (dz0[]) obj;
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                    return;
                }
                return;
            case 7:
                au3 q = au3.q(((j5) obj).a);
                q.getMessagesStorage().a.b(new wt3(q, (byte) 0));
                return;
            case 8:
                ((yn3) obj).updateColors();
                return;
            case 9:
                ((z3f) obj).updateColors();
                return;
            case 10:
                ((m9) obj).updateColors();
                return;
            case 11:
                ((zm3) ((fi2) obj).b).j0.setAlpha(1.0f);
                return;
            case 12:
                Bundle bundle = new Bundle();
                zm3 zm3Var = ((km3) obj).a;
                bundle.putLong("user_id", b6f.h(zm3.M0(zm3Var)).e());
                bundle.putBoolean("my_profile", true);
                zm3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 13:
                zm3 zm3Var2 = ((nm3) obj).L0;
                zm3Var2.showDialog(new lt8((e) zm3Var2, 9, true));
                zm3Var2.D0.setIsEditing(false);
                zm3Var2.l5(false);
                return;
            case 14:
                zm3 zm3Var3 = ((qm3) obj).b;
                zm3Var3.D0.setIsEditing(true);
                zm3Var3.l5(true);
                return;
            case 15:
                an3 an3Var = (an3) obj;
                fo0 fo0Var = an3Var.a;
                fo0Var.a(!fo0Var.f, true);
                nm.i3(an3Var.f, 3000L);
                return;
            case 16:
                ((k5a) obj).W(false);
                return;
            case 17:
                i5a i5aVar = (i5a) obj;
                ll4 ll4Var = i5aVar.E0;
                if (ll4Var != null) {
                    ((hk3) ll4Var).h(false, null, i5aVar.C0, i5aVar.D0);
                    return;
                }
                return;
            case 18:
                xo3 xo3Var = (xo3) obj;
                xo3Var.c = uo3.d;
                xo3Var.M.clear();
                int i = xo3Var.J0;
                if (i >= 0 && i < xo3Var.b()) {
                    xo3Var.g(xo3Var.J0);
                }
                xo3Var.P();
                return;
            case 19:
                dp3 dp3Var = ((bp3) obj).d;
                dp3Var.s = false;
                dp3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(dp3Var);
                dp3Var.J = 0L;
                gpf gpfVar = (gpf) dp3Var;
                hpf hpfVar = gpfVar.P;
                if (hpfVar.d == gpfVar) {
                    hpfVar.h();
                    return;
                }
                return;
            case 20:
                ((fp3) obj).d(null, null);
                return;
            case 21:
                nm.J3((uy1) obj);
                return;
            case 22:
                ((ku3) obj).a(false);
                return;
            case 23:
                ((ww3) obj).a();
                return;
            case 24:
                nm.x1(((yca) obj).b.getEditText());
                return;
            case 25:
                ((zx3) obj).e();
                return;
            case 26:
                ((hy3) obj).removeSelfFromStack();
                return;
            case 27:
                EglBase10Impl.EglConnection.b((EglBase10Impl.EglConnection) obj);
                return;
            case 28:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            default:
                EglRenderer.h((EglRenderer) obj);
                return;
        }
    }

    public ed3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
