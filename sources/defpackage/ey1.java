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
                ey1 ey1Var = chatActivityEnterView.j4;
                if ((!chatActivityEnterView.N0() || !chatActivityEnterView.B()) && !e.hasSheets(chatActivityEnterView.H3) && !chatActivityEnterView.Q2 && chatActivityEnterView.I0 != null && chatActivityEnterView.c4 && !chatActivityEnterView.r3 && !nm.D && !nm.E) {
                    yz1 yz1Var = chatActivityEnterView.R3;
                    if (yz1Var != null) {
                        yz1Var.A0();
                    }
                    chatActivityEnterView.I0.requestFocus();
                    nm.J3(chatActivityEnterView.I0);
                    nm.r(ey1Var);
                    nm.i3(ey1Var, 100L);
                    return;
                }
                return;
            case 1:
                er3 er3Var = chatActivityEnterView.B6;
                if (er3Var != null && er3Var.d) {
                    long j4 = er3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + er3Var.a;
                        if (er3Var.C) {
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
                    nm.i3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                er3 er3Var2 = chatActivityEnterView.B6;
                if (er3Var2 != null) {
                    er3Var2.c();
                }
                try {
                    chatActivityEnterView.K1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    nm.i3(new hx1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                cy1 cy1Var = chatActivityEnterView.N0;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3 && chatActivityEnterView.I0 != null && cy1Var != null) {
                    mq3 mq3Var = chatActivityEnterView.m1;
                    if (mq3Var == null || !mq3Var.q()) {
                        if (chatActivityEnterView.I0.length() != 0) {
                            if (cy1Var.getVisibility() == 0 && cy1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                                chatActivityEnterView.q1(cy1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        nm.i3(this, 50L);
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
