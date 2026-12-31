package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class ro3 implements Runnable {
    public final byte a;
    public final xo3 b;

    public ro3(xo3 xo3Var, byte b) {
        this.a = b;
        this.b = xo3Var;
    }

    @Override
    public final void run() {
        ap3 ap3Var;
        ap3 ap3Var2;
        ap3 ap3Var3;
        byte b = this.a;
        boolean z = false;
        xo3 xo3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = xo3Var.r;
                if ((b2 == 3 || b2 == 4) && !nth.B(xo3Var.f.a.I3)) {
                    xo3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                xo3Var.getClass();
                DictationAsr.D0(true);
                if (xo3Var.r == 1 && xo3Var.J != null) {
                    xo3Var.w.setLanguage(null);
                    bq3 bq3Var = xo3Var.J;
                    zp3 zp3Var = bq3Var.I;
                    Handler handler = bq3Var.f;
                    if (!bq3Var.i && !bq3Var.h && bq3Var.n && bq3Var.l != null) {
                        bq3Var.t = true;
                        bq3Var.x = false;
                        bq3Var.w = false;
                        bq3Var.H = null;
                        bq3Var.G = null;
                        bq3Var.D = 0;
                        bq3Var.E = 0;
                        bq3Var.z = 0;
                        bq3Var.y = 0;
                        bq3Var.F = 0L;
                        bq3Var.C = null;
                        boolean z2 = bq3Var.A;
                        Context context = bq3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.R()) {
                                io3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        io3 io3Var = k0[i];
                                        if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        qe4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + bq3Var.m + ")");
                        handler.removeCallbacks(zp3Var);
                        handler.post(zp3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ux1 ux1Var = xo3Var.f.a.I0;
                if (ux1Var != null) {
                    ux1Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = xo3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                return;
            case 4:
                e eVar = xo3Var.f;
                String C = xo3Var.C();
                ol3 ol3Var = new ol3(xo3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.u1(C, ol3Var);
                return;
            case 5:
                ux1 ux1Var2 = xo3Var.f.a.I0;
                if (ux1Var2 != null) {
                    ux1Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (xo3Var.r == 3 && (ap3Var = xo3Var.s) != null) {
                    ap3Var.e();
                    return;
                }
                return;
            case 7:
                if (xo3Var.r == 1) {
                    xo3Var.R(true);
                    return;
                }
                return;
            case 8:
                if (xo3Var.r == 1) {
                    xo3Var.R(false);
                    return;
                }
                return;
            case 9:
                xo3Var.a(0.0f, 320L, t43.h);
                pm.i3(new ro3(xo3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!xo3Var.s()) {
                    xo3Var.f.d(null);
                    xo3Var.a(0.0f, 240L, t43.g);
                    return;
                }
                return;
            case 11:
                if (!xo3Var.s() && (ap3Var2 = xo3Var.s) != null) {
                    ap3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!xo3Var.s() && (ap3Var3 = xo3Var.s) != null) {
                    ap3Var3.e();
                    return;
                }
                return;
        }
    }
}
