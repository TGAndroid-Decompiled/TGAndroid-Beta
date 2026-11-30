package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public gx1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                gx1 gx1Var = chatActivityEnterView.g4;
                if ((!chatActivityEnterView.K0() || !chatActivityEnterView.z()) && !e.hasSheets(chatActivityEnterView.E3) && !chatActivityEnterView.N2 && chatActivityEnterView.F0 != null && chatActivityEnterView.Z3 && !chatActivityEnterView.o3 && !hl.D && !hl.E) {
                    az1 az1Var = chatActivityEnterView.O3;
                    if (az1Var != null) {
                        az1Var.X0();
                    }
                    chatActivityEnterView.F0.requestFocus();
                    hl.F3(chatActivityEnterView.F0);
                    hl.r(gx1Var);
                    hl.e3(gx1Var, 100L);
                    return;
                }
                return;
            case 1:
                fo3 fo3Var = chatActivityEnterView.z6;
                if (fo3Var != null && fo3Var.d) {
                    long j4 = fo3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + fo3Var.a;
                        if (fo3Var.C) {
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
                    hl.e3(this, j + 16);
                    return;
                }
                chatActivityEnterView.D6 = null;
                chatActivityEnterView.B6 = false;
                chatActivityEnterView.C6 = true;
                chatActivityEnterView.E6 = SystemClock.uptimeMillis();
                fo3 fo3Var2 = chatActivityEnterView.z6;
                if (fo3Var2 != null) {
                    fo3Var2.c();
                }
                try {
                    chatActivityEnterView.E1();
                    return;
                } finally {
                    chatActivityEnterView.C6 = false;
                    hl.e3(new iw1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                ex1 ex1Var = chatActivityEnterView.K0;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3 && chatActivityEnterView.F0 != null && ex1Var != null) {
                    on3 on3Var = chatActivityEnterView.j1;
                    if (on3Var == null || !on3Var.s()) {
                        if (chatActivityEnterView.F0.length() != 0) {
                            if (ex1Var.getVisibility() == 0 && ex1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                                chatActivityEnterView.k1(ex1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        hl.e3(this, 50L);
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
