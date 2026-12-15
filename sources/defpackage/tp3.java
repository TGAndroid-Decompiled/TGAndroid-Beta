package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class tp3 implements Runnable {
    public final byte a;
    public final zp3 b;

    public tp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void run() {
        cq3 cq3Var;
        cq3 cq3Var2;
        cq3 cq3Var3;
        byte b = this.a;
        boolean z = false;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = zp3Var.r;
                if ((b2 == 3 || b2 == 4) && !si3.B(zp3Var.f.a.F3)) {
                    zp3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                zp3Var.getClass();
                DictationAsr.r0(true);
                if (zp3Var.r == 1 && zp3Var.G != null) {
                    zp3Var.w.setLanguage(null);
                    br3 br3Var = zp3Var.G;
                    zq3 zq3Var = br3Var.I;
                    Handler handler = br3Var.f;
                    if (!br3Var.i && !br3Var.h && br3Var.n && br3Var.l != null) {
                        br3Var.t = true;
                        br3Var.x = false;
                        br3Var.w = false;
                        br3Var.H = null;
                        br3Var.G = null;
                        br3Var.D = 0;
                        br3Var.E = 0;
                        br3Var.z = 0;
                        br3Var.y = 0;
                        br3Var.F = 0L;
                        br3Var.C = null;
                        boolean z2 = br3Var.A;
                        Context context = br3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.G()) {
                                jp3[] Z = DictationAsr.Z();
                                int length = Z.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        jp3 jp3Var = Z[i];
                                        if (DictationAsr.C(jp3Var) && DictationAsr.K(jp3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        bg4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + br3Var.m + ")");
                        handler.removeCallbacks(zq3Var);
                        handler.post(zq3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                az1 az1Var = zp3Var.f.a.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = zp3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 4:
                d dVar = zp3Var.f;
                String B = zp3Var.B();
                bi3 bi3Var = new bi3(zp3Var, (byte) 4);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView2.m1(B, bi3Var);
                return;
            case 5:
                az1 az1Var2 = zp3Var.f.a.F0;
                if (az1Var2 != null) {
                    az1Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (zp3Var.r == 3 && (cq3Var = zp3Var.s) != null) {
                    cq3Var.e();
                    return;
                }
                return;
            case 7:
                if (zp3Var.r == 1) {
                    zp3Var.Q(true);
                    return;
                }
                return;
            case 8:
                if (zp3Var.r == 1) {
                    zp3Var.Q(false);
                    return;
                }
                return;
            case 9:
                zp3Var.b(0.0f, 320L, f73.h);
                bm.g3(new tp3(zp3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!zp3Var.s()) {
                    zp3Var.f.d(null);
                    zp3Var.b(0.0f, 240L, f73.g);
                    return;
                }
                return;
            case 11:
                if (!zp3Var.s() && (cq3Var2 = zp3Var.s) != null) {
                    cq3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!zp3Var.s() && (cq3Var3 = zp3Var.s) != null) {
                    cq3Var3.e();
                    return;
                }
                return;
        }
    }
}
