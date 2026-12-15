package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ly1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public ly1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                ly1 ly1Var = chatActivityEnterView.g4;
                if ((!chatActivityEnterView.J0() || !chatActivityEnterView.A()) && !e.hasSheets(chatActivityEnterView.E3) && !chatActivityEnterView.N2 && chatActivityEnterView.F0 != null && chatActivityEnterView.Z3 && !chatActivityEnterView.o3 && !bm.D && !bm.E) {
                    e02 e02Var = chatActivityEnterView.O3;
                    if (e02Var != null) {
                        e02Var.O0();
                    }
                    chatActivityEnterView.F0.requestFocus();
                    bm.H3(chatActivityEnterView.F0);
                    bm.r(ly1Var);
                    bm.g3(ly1Var, 100L);
                    return;
                }
                return;
            case 1:
                nq3 nq3Var = chatActivityEnterView.y6;
                if (nq3Var != null && nq3Var.d) {
                    long j4 = nq3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + nq3Var.a;
                        if (nq3Var.C) {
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
                    bm.g3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                nq3 nq3Var2 = chatActivityEnterView.y6;
                if (nq3Var2 != null) {
                    nq3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    bm.g3(new mx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                jy1 jy1Var = chatActivityEnterView.K0;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3 && chatActivityEnterView.F0 != null && jy1Var != null) {
                    xp3 xp3Var = chatActivityEnterView.j1;
                    if (xp3Var == null || !xp3Var.s()) {
                        if (chatActivityEnterView.F0.length() != 0) {
                            if (jy1Var.getVisibility() == 0 && jy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                                chatActivityEnterView.j1(jy1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.V6 + 1;
                    chatActivityEnterView.V6 = i;
                    if (i < 40) {
                        bm.g3(this, 50L);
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
