package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class gq3 implements Runnable {
    public final byte a;
    public final mq3 b;

    public gq3(mq3 mq3Var, byte b) {
        this.a = b;
        this.b = mq3Var;
    }

    @Override
    public final void run() {
        pq3 pq3Var;
        pq3 pq3Var2;
        pq3 pq3Var3;
        byte b = this.a;
        boolean z = false;
        mq3 mq3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = mq3Var.r;
                if ((b2 == 3 || b2 == 4) && !fj3.B(mq3Var.f.a.I3)) {
                    mq3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                mq3Var.getClass();
                DictationAsr.D0(true);
                if (mq3Var.r == 1 && mq3Var.J != null) {
                    mq3Var.w.setLanguage(null);
                    qr3 qr3Var = mq3Var.J;
                    or3 or3Var = qr3Var.I;
                    Handler handler = qr3Var.f;
                    if (!qr3Var.i && !qr3Var.h && qr3Var.n && qr3Var.l != null) {
                        qr3Var.t = true;
                        qr3Var.x = false;
                        qr3Var.w = false;
                        qr3Var.H = null;
                        qr3Var.G = null;
                        qr3Var.D = 0;
                        qr3Var.E = 0;
                        qr3Var.z = 0;
                        qr3Var.y = 0;
                        qr3Var.F = 0L;
                        qr3Var.C = null;
                        boolean z2 = qr3Var.A;
                        Context context = qr3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.R()) {
                                xp3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        xp3 xp3Var = k0[i];
                                        if (DictationAsr.N(xp3Var) && DictationAsr.V(xp3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        tg4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + qr3Var.m + ")");
                        handler.removeCallbacks(or3Var);
                        handler.post(or3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                uy1 uy1Var = mq3Var.f.a.I0;
                if (uy1Var != null) {
                    uy1Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = mq3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                return;
            case 4:
                e eVar = mq3Var.f;
                String z3 = mq3Var.z();
                en3 en3Var = new en3(mq3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.t1(z3, en3Var);
                return;
            case 5:
                uy1 uy1Var2 = mq3Var.f.a.I0;
                if (uy1Var2 != null) {
                    uy1Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (mq3Var.r == 3 && (pq3Var = mq3Var.s) != null) {
                    pq3Var.e();
                    return;
                }
                return;
            case 7:
                if (mq3Var.r == 1) {
                    mq3Var.P(true);
                    return;
                }
                return;
            case 8:
                if (mq3Var.r == 1) {
                    mq3Var.P(false);
                    return;
                }
                return;
            case 9:
                mq3Var.a(0.0f, 320L, h63.h);
                nm.i3(new gq3(mq3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!mq3Var.q()) {
                    mq3Var.f.d(null);
                    mq3Var.a(0.0f, 240L, h63.g);
                    return;
                }
                return;
            case 11:
                if (!mq3Var.q() && (pq3Var2 = mq3Var.s) != null) {
                    pq3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!mq3Var.q() && (pq3Var3 = mq3Var.s) != null) {
                    pq3Var3.e();
                    return;
                }
                return;
        }
    }
}
