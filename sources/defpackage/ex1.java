package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ex1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public ex1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                ex1 ex1Var = chatActivityEnterView.j4;
                if ((!chatActivityEnterView.N0() || !chatActivityEnterView.B()) && !e.hasSheets(chatActivityEnterView.H3) && !chatActivityEnterView.Q2 && chatActivityEnterView.I0 != null && chatActivityEnterView.c4 && !chatActivityEnterView.r3 && !pm.D && !pm.E) {
                    vy1 vy1Var = chatActivityEnterView.R3;
                    if (vy1Var != null) {
                        vy1Var.B0();
                    }
                    chatActivityEnterView.I0.requestFocus();
                    pm.J3(chatActivityEnterView.I0);
                    pm.r(ex1Var);
                    pm.i3(ex1Var, 100L);
                    return;
                }
                return;
            case 1:
                pp3 pp3Var = chatActivityEnterView.B6;
                if (pp3Var != null && pp3Var.d) {
                    long j4 = pp3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + pp3Var.a;
                        if (pp3Var.C) {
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
                    pm.i3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                pp3 pp3Var2 = chatActivityEnterView.B6;
                if (pp3Var2 != null) {
                    pp3Var2.c();
                }
                try {
                    chatActivityEnterView.L1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    pm.i3(new fw1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                cx1 cx1Var = chatActivityEnterView.N0;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3 && chatActivityEnterView.I0 != null && cx1Var != null) {
                    xo3 xo3Var = chatActivityEnterView.m1;
                    if (xo3Var == null || !xo3Var.s()) {
                        if (chatActivityEnterView.I0.length() != 0) {
                            if (cx1Var.getVisibility() == 0 && cx1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                                chatActivityEnterView.r1(cx1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        pm.i3(this, 50L);
                        return;
                    }
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = chatActivityEnterView.Z0;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    chatActivityEnterView.Z0.start();
                    return;
                }
                return;
        }
    }
}
