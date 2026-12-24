package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ey1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public ey1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        long j3;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                ey1 ey1Var = chatActivityEnterView.g4;
                if ((!chatActivityEnterView.K0() || !chatActivityEnterView.B()) && !e.hasSheets(chatActivityEnterView.E3) && !chatActivityEnterView.N2 && chatActivityEnterView.F0 != null && chatActivityEnterView.Z3 && !chatActivityEnterView.o3 && !bm.D && !bm.E) {
                    xz1 xz1Var = chatActivityEnterView.O3;
                    if (xz1Var != null) {
                        xz1Var.K0();
                    }
                    chatActivityEnterView.F0.requestFocus();
                    bm.I3(chatActivityEnterView.F0);
                    bm.r(ey1Var);
                    bm.h3(ey1Var, 100L);
                    return;
                }
                return;
            case 1:
                tq3 tq3Var = chatActivityEnterView.y6;
                if (tq3Var != null && tq3Var.d) {
                    long j4 = tq3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + tq3Var.a;
                        if (tq3Var.C) {
                            j2 = 180;
                        } else {
                            j2 = 0;
                        }
                        j3 = j5 + j2;
                    }
                    j = j3 - SystemClock.uptimeMillis();
                } else {
                    j = 0;
                }
                if (j > 0) {
                    bm.h3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                tq3 tq3Var2 = chatActivityEnterView.y6;
                if (tq3Var2 != null) {
                    tq3Var2.c();
                }
                try {
                    chatActivityEnterView.E1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    bm.h3(new gx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                cy1 cy1Var = chatActivityEnterView.K0;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3 && chatActivityEnterView.F0 != null && cy1Var != null) {
                    cq3 cq3Var = chatActivityEnterView.j1;
                    if (cq3Var == null || !cq3Var.s()) {
                        if (chatActivityEnterView.F0.length() != 0) {
                            if (cy1Var.getVisibility() == 0 && cy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                                chatActivityEnterView.k1(cy1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.V6 + 1;
                    chatActivityEnterView.V6 = i;
                    if (i < 40) {
                        bm.h3(this, 50L);
                        return;
                    }
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = chatActivityEnterView.W0;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    chatActivityEnterView.W0.start();
                    return;
                }
                return;
        }
    }
}
