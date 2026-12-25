package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class e02 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public e02(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                e02 e02Var = chatActivityEnterView.j4;
                if ((!chatActivityEnterView.N0() || !chatActivityEnterView.C()) && !e.hasSheets(chatActivityEnterView.H3) && !chatActivityEnterView.Q2 && chatActivityEnterView.I0 != null && chatActivityEnterView.c4 && !chatActivityEnterView.r3 && !cn.D && !cn.E) {
                    y12 y12Var = chatActivityEnterView.R3;
                    if (y12Var != null) {
                        y12Var.I0();
                    }
                    chatActivityEnterView.I0.requestFocus();
                    cn.I3(chatActivityEnterView.I0);
                    cn.r(e02Var);
                    cn.h3(e02Var, 100L);
                    return;
                }
                return;
            case 1:
                ju3 ju3Var = chatActivityEnterView.B6;
                if (ju3Var != null && ju3Var.d) {
                    long j4 = ju3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + ju3Var.a;
                        if (ju3Var.C) {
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
                    cn.h3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                ju3 ju3Var2 = chatActivityEnterView.B6;
                if (ju3Var2 != null) {
                    ju3Var2.c();
                }
                try {
                    chatActivityEnterView.K1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    cn.h3(new gz1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                c02 c02Var = chatActivityEnterView.N0;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3 && chatActivityEnterView.I0 != null && c02Var != null) {
                    st3 st3Var = chatActivityEnterView.m1;
                    if (st3Var == null || !st3Var.s()) {
                        if (chatActivityEnterView.I0.length() != 0) {
                            if (c02Var.getVisibility() == 0 && c02Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                                chatActivityEnterView.q1(c02Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        cn.h3(this, 50L);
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
