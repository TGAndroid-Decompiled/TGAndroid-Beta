package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class hs3 implements Runnable {
    public final byte a;
    public final ns3 b;

    public hs3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override
    public final void run() {
        qs3 qs3Var;
        qs3 qs3Var2;
        qs3 qs3Var3;
        byte b = this.a;
        boolean z = false;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = ns3Var.r;
                if ((b2 == 3 || b2 == 4) && !gl3.B(ns3Var.f.a.I3)) {
                    ns3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                ns3Var.getClass();
                DictationAsr.s0(true);
                if (ns3Var.r == 1 && ns3Var.J != null) {
                    ns3Var.w.setLanguage(null);
                    qt3 qt3Var = ns3Var.J;
                    ot3 ot3Var = qt3Var.I;
                    Handler handler = qt3Var.f;
                    if (!qt3Var.i && !qt3Var.h && qt3Var.n && qt3Var.l != null) {
                        qt3Var.t = true;
                        qt3Var.x = false;
                        qt3Var.w = false;
                        qt3Var.H = null;
                        qt3Var.G = null;
                        qt3Var.D = 0;
                        qt3Var.E = 0;
                        qt3Var.z = 0;
                        qt3Var.y = 0;
                        qt3Var.F = 0L;
                        qt3Var.C = null;
                        boolean z2 = qt3Var.A;
                        Context context = qt3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.H()) {
                                yr3[] a0 = DictationAsr.a0();
                                int length = a0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        yr3 yr3Var = a0[i];
                                        if (DictationAsr.D(yr3Var) && DictationAsr.L(yr3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        pj4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + qt3Var.m + ")");
                        handler.removeCallbacks(ot3Var);
                        handler.post(ot3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                yz1 yz1Var = ns3Var.f.a.I0;
                if (yz1Var != null) {
                    yz1Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = ns3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                return;
            case 4:
                e eVar = ns3Var.f;
                String B = ns3Var.B();
                gp3 gp3Var = new gp3(ns3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView2.p1(B, gp3Var);
                return;
            case 5:
                yz1 yz1Var2 = ns3Var.f.a.I0;
                if (yz1Var2 != null) {
                    yz1Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (ns3Var.r == 3 && (qs3Var = ns3Var.s) != null) {
                    qs3Var.e();
                    return;
                }
                return;
            case 7:
                if (ns3Var.r == 1) {
                    ns3Var.Q(true);
                    return;
                }
                return;
            case 8:
                if (ns3Var.r == 1) {
                    ns3Var.Q(false);
                    return;
                }
                return;
            case 9:
                ns3Var.a(0.0f, 320L, i83.h);
                cm.g3(new hs3(ns3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!ns3Var.s()) {
                    ns3Var.f.d(null);
                    ns3Var.a(0.0f, 240L, i83.g);
                    return;
                }
                return;
            case 11:
                if (!ns3Var.s() && (qs3Var2 = ns3Var.s) != null) {
                    qs3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!ns3Var.s() && (qs3Var3 = ns3Var.s) != null) {
                    qs3Var3.e();
                    return;
                }
                return;
        }
    }
}
