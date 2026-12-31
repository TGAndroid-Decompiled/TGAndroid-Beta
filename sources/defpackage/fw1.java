package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public fw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                ny1 ny1Var = chatActivityEnterView.Y0;
                if (ny1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        ny1Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                wu1 wu1Var = chatActivityEnterView.H3;
                if (wu1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.K2(wu1Var.e, wu1Var.z8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.T2();
                return;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                vy1 vy1Var = chatActivityEnterView.R3;
                if (vy1Var != null) {
                    vy1Var.v(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 4:
            case 26:
                chatActivityEnterView.y2();
                return;
            case 5:
                float f5 = ChatActivityEnterView.s9;
                pm.F2(chatActivityEnterView.R);
                return;
            case 6:
                float f6 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.b3 && !chatActivityEnterView.Q2 && chatActivityEnterView.T3 != null) {
                    chatActivityEnterView.F0().v();
                    return;
                }
                return;
            case 7:
                float f7 = ChatActivityEnterView.s9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.w1();
                return;
            case 8:
                float f8 = ChatActivityEnterView.s9;
                j41.b0(chatActivityEnterView.H3).T(rf6.M0(2131752654, null)).j();
                return;
            case 9:
                float f9 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.s7 != 0 && !chatActivityEnterView.C1()) {
                    chatActivityEnterView.R(true);
                    return;
                }
                return;
            case 10:
                float f10 = ChatActivityEnterView.s9;
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null) {
                    ux1Var.setText("");
                    return;
                }
                return;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                ux1 ux1Var2 = chatActivityEnterView.I0;
                if (ux1Var2 != null) {
                    ux1Var2.setText("");
                }
                chatActivityEnterView.R(true);
                return;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                wu1 wu1Var2 = chatActivityEnterView.H3;
                if (wu1Var2 == null || wu1Var2.isLastFragment()) {
                    chatActivityEnterView.W();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                w97 w97Var = chatActivityEnterView.P0;
                if (w97Var != null) {
                    w97Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                pm.i3(new jv1(chatActivityEnterView, (byte) 2), 120L);
                return;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                sk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new hx1(chatActivityEnterView), chatActivityEnterView.N4);
                return;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.M1(true, 2147483646, 0, 0L, true);
                w97 w97Var2 = chatActivityEnterView2.P0;
                if (w97Var2 != null) {
                    w97Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                w97 w97Var3 = chatActivityEnterView.P0;
                if (w97Var3 != null) {
                    w97Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                pm.i3(new jv1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                w97 w97Var4 = chatActivityEnterView.P0;
                if (w97Var4 != null) {
                    w97Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                qd.e(chatActivityEnterView.U, chatActivityEnterView.n(), null);
                chatActivityEnterView.y2();
                pm.i3(new jv1(chatActivityEnterView, (byte) 3), 320L);
                return;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                wu1 wu1Var3 = chatActivityEnterView.H3;
                trc trcVar = chatActivityEnterView.w2;
                if (trcVar != null && chatActivityEnterView.I0 != null && wu1Var3 != null) {
                    gg7.w1(chatActivityEnterView.U);
                    boolean z = n21.a;
                    zk9 zk9Var = new zk9(trcVar);
                    zk9Var.e = true;
                    zk9Var.setResourceProvider(chatActivityEnterView.N4);
                    zk9Var.N = wu1Var3;
                    zk9Var.s = wu1Var3.Y;
                    zk9Var.w = wu1Var3.e0;
                    zk9Var.P = new fw1(chatActivityEnterView, (byte) 24);
                    zk9Var.O = new fw1(chatActivityEnterView, (byte) 25);
                    wu1Var3.presentFragment(zk9Var);
                    return;
                }
                return;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                wu1 wu1Var4 = chatActivityEnterView.H3;
                if (wu1Var4 != null) {
                    wu1Var4.showDialog(new gq8((e) wu1Var4, 43, true));
                    return;
                }
                return;
            case 20:
                float f20 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3) {
                    chatActivityEnterView.R(true);
                    return;
                }
                return;
            case 21:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.t2(true, true);
                chatActivityEnterView.c0 = null;
                return;
            case 22:
                float f22 = ChatActivityEnterView.s9;
                chatActivityEnterView.z1();
                return;
            case 23:
                float f23 = ChatActivityEnterView.s9;
                chatActivityEnterView.B0(false);
                return;
            case 24:
                float f24 = ChatActivityEnterView.s9;
                ux1 ux1Var3 = chatActivityEnterView.I0;
                if (ux1Var3 != null) {
                    ux1Var3.setText("");
                    return;
                }
                return;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                ux1 ux1Var4 = chatActivityEnterView.I0;
                if (ux1Var4 != null) {
                    ux1Var4.setText("");
                }
                chatActivityEnterView.R(true);
                return;
            case 27:
                float f26 = ChatActivityEnterView.s9;
                chatActivityEnterView.I();
                return;
            case 28:
                float f27 = ChatActivityEnterView.s9;
                chatActivityEnterView.o();
                return;
            default:
                float f28 = ChatActivityEnterView.s9;
                chatActivityEnterView.t0();
                return;
        }
    }
}
