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
                if ((!chatActivityEnterView.K0() || !chatActivityEnterView.z()) && !e.hasSheets(chatActivityEnterView.E3) && !chatActivityEnterView.N2 && chatActivityEnterView.F0 != null && chatActivityEnterView.Z3 && !chatActivityEnterView.o3 && !hm.D && !hm.E) {
                    xz1 xz1Var = chatActivityEnterView.O3;
                    if (xz1Var != null) {
                        xz1Var.W0();
                    }
                    chatActivityEnterView.F0.requestFocus();
                    hm.E3(chatActivityEnterView.F0);
                    hm.r(ey1Var);
                    hm.d3(ey1Var, 100L);
                    return;
                }
                return;
            case 1:
                zo3 zo3Var = chatActivityEnterView.z6;
                if (zo3Var != null && zo3Var.d) {
                    long j4 = zo3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + zo3Var.a;
                        if (zo3Var.C) {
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
                    hm.d3(this, j + 16);
                    return;
                }
                chatActivityEnterView.D6 = null;
                chatActivityEnterView.B6 = false;
                chatActivityEnterView.C6 = true;
                chatActivityEnterView.E6 = SystemClock.uptimeMillis();
                zo3 zo3Var2 = chatActivityEnterView.z6;
                if (zo3Var2 != null) {
                    zo3Var2.c();
                }
                try {
                    chatActivityEnterView.G1();
                    return;
                } finally {
                    chatActivityEnterView.C6 = false;
                    hm.d3(new ix1(chatActivityEnterView, (byte) 27), 450L);
                }
            case 2:
                cy1 cy1Var = chatActivityEnterView.K0;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3 && chatActivityEnterView.F0 != null && cy1Var != null) {
                    io3 io3Var = chatActivityEnterView.j1;
                    if (io3Var == null || !io3Var.s()) {
                        if (chatActivityEnterView.F0.length() != 0) {
                            if (cy1Var.getVisibility() == 0 && cy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                                chatActivityEnterView.m1(cy1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        hm.d3(this, 50L);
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
