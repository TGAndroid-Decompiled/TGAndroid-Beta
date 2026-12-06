package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ky1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public ky1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                ky1 ky1Var = chatActivityEnterView.g4;
                if ((!chatActivityEnterView.J0() || !chatActivityEnterView.A()) && !e.hasSheets(chatActivityEnterView.E3) && !chatActivityEnterView.N2 && chatActivityEnterView.F0 != null && chatActivityEnterView.Z3 && !chatActivityEnterView.o3 && !ul.D && !ul.E) {
                    e02 e02Var = chatActivityEnterView.O3;
                    if (e02Var != null) {
                        e02Var.Z0();
                    }
                    chatActivityEnterView.F0.requestFocus();
                    ul.G3(chatActivityEnterView.F0);
                    ul.r(ky1Var);
                    ul.f3(ky1Var, 100L);
                    return;
                }
                return;
            case 1:
                yp3 yp3Var = chatActivityEnterView.y6;
                if (yp3Var != null && yp3Var.d) {
                    long j4 = yp3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + yp3Var.a;
                        if (yp3Var.C) {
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
                    ul.f3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                yp3 yp3Var2 = chatActivityEnterView.y6;
                if (yp3Var2 != null) {
                    yp3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    ul.f3(new mx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                iy1 iy1Var = chatActivityEnterView.K0;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3 && chatActivityEnterView.F0 != null && iy1Var != null) {
                    ip3 ip3Var = chatActivityEnterView.j1;
                    if (ip3Var == null || !ip3Var.s()) {
                        if (chatActivityEnterView.F0.length() != 0) {
                            if (iy1Var.getVisibility() == 0 && iy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                                chatActivityEnterView.j1(iy1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.X6 + 1;
                    chatActivityEnterView.X6 = i;
                    if (i < 40) {
                        ul.f3(this, 50L);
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
