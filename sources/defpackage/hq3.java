package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class hq3 implements Runnable {
    public final byte a;
    public final nq3 b;

    public hq3(nq3 nq3Var, byte b) {
        this.a = b;
        this.b = nq3Var;
    }

    @Override
    public final void run() {
        qq3 qq3Var;
        qq3 qq3Var2;
        qq3 qq3Var3;
        byte b = this.a;
        boolean z = false;
        nq3 nq3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = nq3Var.r;
                if ((b2 == 3 || b2 == 4) && !gj3.B(nq3Var.f.a.I3)) {
                    nq3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                nq3Var.getClass();
                DictationAsr.D0(true);
                if (nq3Var.r == 1 && nq3Var.J != null) {
                    nq3Var.w.setLanguage(null);
                    rr3 rr3Var = nq3Var.J;
                    pr3 pr3Var = rr3Var.I;
                    Handler handler = rr3Var.f;
                    if (!rr3Var.i && !rr3Var.h && rr3Var.n && rr3Var.l != null) {
                        rr3Var.t = true;
                        rr3Var.x = false;
                        rr3Var.w = false;
                        rr3Var.H = null;
                        rr3Var.G = null;
                        rr3Var.D = 0;
                        rr3Var.E = 0;
                        rr3Var.z = 0;
                        rr3Var.y = 0;
                        rr3Var.F = 0L;
                        rr3Var.C = null;
                        boolean z2 = rr3Var.A;
                        Context context = rr3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.R()) {
                                yp3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        yp3 yp3Var = k0[i];
                                        if (DictationAsr.N(yp3Var) && DictationAsr.V(yp3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        ug4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + rr3Var.m + ")");
                        handler.removeCallbacks(pr3Var);
                        handler.post(pr3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                vy1 vy1Var = nq3Var.f.a.I0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = nq3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                return;
            case 4:
                e eVar = nq3Var.f;
                String A = nq3Var.A();
                fn3 fn3Var = new fn3(nq3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.t1(A, fn3Var);
                return;
            case 5:
                vy1 vy1Var2 = nq3Var.f.a.I0;
                if (vy1Var2 != null) {
                    vy1Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (nq3Var.r == 3 && (qq3Var = nq3Var.s) != null) {
                    qq3Var.e();
                    return;
                }
                return;
            case 7:
                if (nq3Var.r == 1) {
                    nq3Var.R(true);
                    return;
                }
                return;
            case 8:
                if (nq3Var.r == 1) {
                    nq3Var.R(false);
                    return;
                }
                return;
            case 9:
                nq3Var.a(0.0f, 320L, i63.h);
                nm.i3(new hq3(nq3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!nq3Var.q()) {
                    nq3Var.f.d(null);
                    nq3Var.a(0.0f, 240L, i63.g);
                    return;
                }
                return;
            case 11:
                if (!nq3Var.q() && (qq3Var2 = nq3Var.s) != null) {
                    qq3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!nq3Var.q() && (qq3Var3 = nq3Var.s) != null) {
                    qq3Var3.e();
                    return;
                }
                return;
        }
    }
}
