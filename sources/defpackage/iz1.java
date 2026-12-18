package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iz1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public iz1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                iz1 iz1Var = chatActivityEnterView.j4;
                if ((!chatActivityEnterView.M0() || !chatActivityEnterView.A()) && !e.hasSheets(chatActivityEnterView.H3) && !chatActivityEnterView.Q2 && chatActivityEnterView.I0 != null && chatActivityEnterView.c4 && !chatActivityEnterView.r3 && !cm.D && !cm.E) {
                    c12 c12Var = chatActivityEnterView.R3;
                    if (c12Var != null) {
                        c12Var.J0();
                    }
                    chatActivityEnterView.I0.requestFocus();
                    cm.H3(chatActivityEnterView.I0);
                    cm.r(iz1Var);
                    cm.g3(iz1Var, 100L);
                    return;
                }
                return;
            case 1:
                et3 et3Var = chatActivityEnterView.B6;
                if (et3Var != null && et3Var.d) {
                    long j4 = et3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + et3Var.a;
                        if (et3Var.C) {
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
                    cm.g3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                et3 et3Var2 = chatActivityEnterView.B6;
                if (et3Var2 != null) {
                    et3Var2.c();
                }
                try {
                    chatActivityEnterView.G1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    cm.g3(new iy1(chatActivityEnterView, (byte) 27), 450L);
                }
            case 2:
                gz1 gz1Var = chatActivityEnterView.N0;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3 && chatActivityEnterView.I0 != null && gz1Var != null) {
                    ns3 ns3Var = chatActivityEnterView.m1;
                    if (ns3Var == null || !ns3Var.s()) {
                        if (chatActivityEnterView.I0.length() != 0) {
                            if (gz1Var.getVisibility() == 0 && gz1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                                chatActivityEnterView.m1(gz1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        cm.g3(this, 50L);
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
