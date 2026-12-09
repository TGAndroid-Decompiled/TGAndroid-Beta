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
public final class ed3 implements Runnable {
    public final byte a;
    public final Object b;

    public ed3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        wwa wwaVar;
        l94 l94Var;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd3 fd3Var = (fd3) obj;
                if (!fd3Var.c) {
                    ut3 ut3Var = fd3Var.b;
                    if (ut3Var != null) {
                        ut3Var.c(fd3Var.a);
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
                vf3 vf3Var = (vf3) obj;
                if (vf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (wwaVar = vf3Var.i) != null && wwaVar.b && (l94Var = vf3Var.a) != null) {
                    l94Var.h.c(10, null).b();
                    return;
                }
                return;
            case 3:
                ((zf3) obj).i.E();
                return;
            case 4:
                vy0[] vy0VarArr = (vy0[]) obj;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                    return;
                }
                return;
            case 5:
                ws3 q = ws3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new ss3(q, (byte) 0));
                return;
            case 6:
                ((an3) obj).updateColors();
                return;
            case 7:
                ((nhc) obj).updateColors();
                return;
            case 8:
                ((n9) obj).updateColors();
                return;
            case 9:
                ((bm3) ((op2) obj).b).g0.setAlpha(1.0f);
                return;
            case 10:
                Bundle bundle = new Bundle();
                bm3 bm3Var = ((ml3) obj).a;
                i = ((e) bm3Var).currentAccount;
                bundle.putLong("user_id", njc.h(i).e());
                bundle.putBoolean("my_profile", true);
                bm3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 11:
                bm3 bm3Var2 = ((pl3) obj).I0;
                bm3Var2.showDialog(new ys8((e) bm3Var2, 9, true));
                bm3Var2.A0.setIsEditing(false);
                bm3Var2.d5(false);
                return;
            case 12:
                bm3 bm3Var3 = ((sl3) obj).b;
                bm3Var3.A0.setIsEditing(true);
                bm3Var3.d5(true);
                return;
            case 13:
                cm3 cm3Var = (cm3) obj;
                nn0 nn0Var = cm3Var.a;
                nn0Var.a(!nn0Var.f, true);
                bm.g3(cm3Var.f, 3000L);
                return;
            case 14:
                ((f5a) obj).W(false);
                return;
            case 15:
                d5a d5aVar = (d5a) obj;
                ak4 ak4Var = d5aVar.B0;
                if (ak4Var != null) {
                    ((hj3) ak4Var).i(false, null, d5aVar.z0, d5aVar.A0);
                    return;
                }
                return;
            case 16:
                zn3 zn3Var = (zn3) obj;
                zn3Var.c = wn3.d;
                zn3Var.J.clear();
                int i2 = zn3Var.G0;
                if (i2 >= 0 && i2 < zn3Var.b()) {
                    zn3Var.g(zn3Var.G0);
                }
                zn3Var.P();
                return;
            case 17:
                fo3 fo3Var = ((do3) obj).d;
                fo3Var.s = false;
                fo3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(fo3Var);
                fo3Var.G = 0L;
                u0d u0dVar = (u0d) fo3Var;
                v0d v0dVar = u0dVar.M;
                if (v0dVar.d == u0dVar) {
                    v0dVar.h();
                    return;
                }
                return;
            case 18:
                ((ho3) obj).d(null, null);
                return;
            case 19:
                bm.H3((ez1) obj);
                return;
            case 20:
                ((gt3) obj).a(false);
                return;
            case 21:
                ((tv3) obj).a();
                return;
            case 22:
                bm.w1(((tca) obj).b.getEditText());
                return;
            case 23:
                ((xw3) obj).e();
                return;
            case 24:
                ((fx3) obj).removeSelfFromStack();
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
                v11.u(((wx3) ((pv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
