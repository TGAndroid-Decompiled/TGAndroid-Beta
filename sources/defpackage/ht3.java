package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class ht3 implements Runnable {
    public final byte a;
    public final nt3 b;

    public ht3(nt3 nt3Var, byte b) {
        this.a = b;
        this.b = nt3Var;
    }

    @Override
    public final void run() {
        qt3 qt3Var;
        qt3 qt3Var2;
        qt3 qt3Var3;
        byte b = this.a;
        boolean z = false;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = nt3Var.r;
                if ((b2 == 3 || b2 == 4) && !dm3.B(nt3Var.f.a.I3)) {
                    nt3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                nt3Var.getClass();
                DictationAsr.D0(true);
                if (nt3Var.r == 1 && nt3Var.J != null) {
                    nt3Var.w.setLanguage(null);
                    ru3 ru3Var = nt3Var.J;
                    pu3 pu3Var = ru3Var.I;
                    Handler handler = ru3Var.f;
                    if (!ru3Var.i && !ru3Var.h && ru3Var.n && ru3Var.l != null) {
                        ru3Var.t = true;
                        ru3Var.x = false;
                        ru3Var.w = false;
                        ru3Var.H = null;
                        ru3Var.G = null;
                        ru3Var.D = 0;
                        ru3Var.E = 0;
                        ru3Var.z = 0;
                        ru3Var.y = 0;
                        ru3Var.F = 0L;
                        ru3Var.C = null;
                        boolean z2 = ru3Var.A;
                        Context context = ru3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.R()) {
                                ys3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        ys3 ys3Var = k0[i];
                                        if (DictationAsr.N(ys3Var) && DictationAsr.V(ys3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        mk4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + ru3Var.m + ")");
                        handler.removeCallbacks(pu3Var);
                        handler.post(pu3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                p02 p02Var = nt3Var.f.a.I0;
                if (p02Var != null) {
                    p02Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = nt3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                return;
            case 4:
                e eVar = nt3Var.f;
                String B = nt3Var.B();
                eq3 eq3Var = new eq3(nt3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.t1(B, eq3Var);
                return;
            case 5:
                p02 p02Var2 = nt3Var.f.a.I0;
                if (p02Var2 != null) {
                    p02Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (nt3Var.r == 3 && (qt3Var = nt3Var.s) != null) {
                    qt3Var.e();
                    return;
                }
                return;
            case 7:
                if (nt3Var.r == 1) {
                    nt3Var.Q(true);
                    return;
                }
                return;
            case 8:
                if (nt3Var.r == 1) {
                    nt3Var.Q(false);
                    return;
                }
                return;
            case 9:
                nt3Var.a(0.0f, 320L, d93.h);
                an.i3(new ht3(nt3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!nt3Var.s()) {
                    nt3Var.f.d(null);
                    nt3Var.a(0.0f, 240L, d93.g);
                    return;
                }
                return;
            case 11:
                if (!nt3Var.s() && (qt3Var2 = nt3Var.s) != null) {
                    qt3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!nt3Var.s() && (qt3Var3 = nt3Var.s) != null) {
                    qt3Var3.e();
                    return;
                }
                return;
        }
    }
}
