package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public hx1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                pz1 pz1Var = chatActivityEnterView.Y0;
                if (pz1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        pz1Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                yv1 yv1Var = chatActivityEnterView.H3;
                if (yv1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.J2(yv1Var.e, yv1Var.z8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.R2();
                return;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    zz1Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 4:
            case 26:
                chatActivityEnterView.x2();
                return;
            case 5:
                float f5 = ChatActivityEnterView.s9;
                nm.F2(chatActivityEnterView.R);
                return;
            case 6:
                float f6 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.b3 && !chatActivityEnterView.Q2 && chatActivityEnterView.T3 != null) {
                    chatActivityEnterView.G0().t();
                    return;
                }
                return;
            case 7:
                float f7 = ChatActivityEnterView.s9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.v1();
                return;
            case 8:
                float f8 = ChatActivityEnterView.s9;
                v41.b0(chatActivityEnterView.H3).T(fj6.M0(2131752654, null)).j();
                return;
            case 9:
                float f9 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.s7 != 0 && !chatActivityEnterView.B1()) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 10:
                float f10 = ChatActivityEnterView.s9;
                vy1 vy1Var = chatActivityEnterView.I0;
                if (vy1Var != null) {
                    vy1Var.setText("");
                    return;
                }
                return;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                vy1 vy1Var2 = chatActivityEnterView.I0;
                if (vy1Var2 != null) {
                    vy1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                yv1 yv1Var2 = chatActivityEnterView.H3;
                if (yv1Var2 == null || yv1Var2.isLastFragment()) {
                    chatActivityEnterView.X();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                be7 be7Var = chatActivityEnterView.P0;
                if (be7Var != null) {
                    be7Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                nm.i3(new lw1(chatActivityEnterView, (byte) 2), 120L);
                return;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new iy1(chatActivityEnterView), chatActivityEnterView.N4);
                return;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.L1(true, 2147483646, 0, 0L, true);
                be7 be7Var2 = chatActivityEnterView2.P0;
                if (be7Var2 != null) {
                    be7Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                be7 be7Var3 = chatActivityEnterView.P0;
                if (be7Var3 != null) {
                    be7Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                nm.i3(new lw1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                be7 be7Var4 = chatActivityEnterView.P0;
                if (be7Var4 != null) {
                    be7Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                od.e(chatActivityEnterView.U, chatActivityEnterView.n(), null);
                chatActivityEnterView.x2();
                nm.i3(new lw1(chatActivityEnterView, (byte) 3), 320L);
                return;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                yv1 yv1Var3 = chatActivityEnterView.H3;
                qoc qocVar = chatActivityEnterView.w2;
                if (qocVar != null && chatActivityEnterView.I0 != null && yv1Var3 != null) {
                    mk7.w1(chatActivityEnterView.U);
                    boolean z = z21.a;
                    qq9 qq9Var = new qq9(qocVar);
                    qq9Var.e = true;
                    qq9Var.setResourceProvider(chatActivityEnterView.N4);
                    qq9Var.N = yv1Var3;
                    qq9Var.s = yv1Var3.Y;
                    qq9Var.w = yv1Var3.e0;
                    qq9Var.P = new hx1(chatActivityEnterView, (byte) 24);
                    qq9Var.O = new hx1(chatActivityEnterView, (byte) 25);
                    yv1Var3.presentFragment(qq9Var);
                    return;
                }
                return;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                yv1 yv1Var4 = chatActivityEnterView.H3;
                if (yv1Var4 != null) {
                    yv1Var4.showDialog(new dv8((e) yv1Var4, 43, true));
                    return;
                }
                return;
            case 20:
                float f20 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 21:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.s2(true, true);
                chatActivityEnterView.c0 = null;
                return;
            case 22:
                float f22 = ChatActivityEnterView.s9;
                chatActivityEnterView.y1();
                return;
            case 23:
                float f23 = ChatActivityEnterView.s9;
                chatActivityEnterView.C0(false);
                return;
            case 24:
                float f24 = ChatActivityEnterView.s9;
                vy1 vy1Var3 = chatActivityEnterView.I0;
                if (vy1Var3 != null) {
                    vy1Var3.setText("");
                    return;
                }
                return;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                vy1 vy1Var4 = chatActivityEnterView.I0;
                if (vy1Var4 != null) {
                    vy1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 27:
                float f26 = ChatActivityEnterView.s9;
                chatActivityEnterView.J();
                return;
            case 28:
                float f27 = ChatActivityEnterView.s9;
                chatActivityEnterView.o();
                return;
            default:
                float f28 = ChatActivityEnterView.s9;
                chatActivityEnterView.u0();
                return;
        }
    }
}
