package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class bz1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public bz1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                j12 j12Var = chatActivityEnterView.Y0;
                if (j12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        j12Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                rx1 rx1Var = chatActivityEnterView.H3;
                if (rx1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.J2(rx1Var.e, rx1Var.z8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.R2();
                return;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                t12 t12Var = chatActivityEnterView.R3;
                if (t12Var != null) {
                    t12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 4:
            case 26:
                chatActivityEnterView.x2();
                return;
            case 5:
                float f5 = ChatActivityEnterView.s9;
                an.F2(chatActivityEnterView.R);
                return;
            case 6:
                float f6 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.b3 && !chatActivityEnterView.Q2 && chatActivityEnterView.T3 != null) {
                    chatActivityEnterView.G0().v();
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
                x51.b0(chatActivityEnterView.H3).T(qo6.M0(2131752654, null)).j();
                return;
            case 9:
                float f9 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.s7 != 0 && !chatActivityEnterView.B1()) {
                    chatActivityEnterView.R(true);
                    return;
                }
                return;
            case 10:
                float f10 = ChatActivityEnterView.s9;
                p02 p02Var = chatActivityEnterView.I0;
                if (p02Var != null) {
                    p02Var.setText("");
                    return;
                }
                return;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                p02 p02Var2 = chatActivityEnterView.I0;
                if (p02Var2 != null) {
                    p02Var2.setText("");
                }
                chatActivityEnterView.R(true);
                return;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                rx1 rx1Var2 = chatActivityEnterView.H3;
                if (rx1Var2 == null || rx1Var2.isLastFragment()) {
                    chatActivityEnterView.W();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                vj7 vj7Var = chatActivityEnterView.P0;
                if (vj7Var != null) {
                    vj7Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                an.i3(new fy1(chatActivityEnterView, (byte) 2), 120L);
                return;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new c02(chatActivityEnterView), chatActivityEnterView.N4);
                return;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.L1(true, 2147483646, 0, 0L, true);
                vj7 vj7Var2 = chatActivityEnterView2.P0;
                if (vj7Var2 != null) {
                    vj7Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                vj7 vj7Var3 = chatActivityEnterView.P0;
                if (vj7Var3 != null) {
                    vj7Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                an.i3(new fy1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                vj7 vj7Var4 = chatActivityEnterView.P0;
                if (vj7Var4 != null) {
                    vj7Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                sd.e(chatActivityEnterView.U, chatActivityEnterView.n(), null);
                chatActivityEnterView.x2();
                an.i3(new fy1(chatActivityEnterView, (byte) 3), 320L);
                return;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                rx1 rx1Var3 = chatActivityEnterView.H3;
                r7c r7cVar = chatActivityEnterView.w2;
                if (r7cVar != null && chatActivityEnterView.I0 != null && rx1Var3 != null) {
                    kq7.w1(chatActivityEnterView.U);
                    boolean z = a41.a;
                    ey9 ey9Var = new ey9(r7cVar);
                    ey9Var.e = true;
                    ey9Var.setResourceProvider(chatActivityEnterView.N4);
                    ey9Var.N = rx1Var3;
                    ey9Var.s = rx1Var3.Y;
                    ey9Var.w = rx1Var3.e0;
                    ey9Var.P = new bz1(chatActivityEnterView, (byte) 24);
                    ey9Var.O = new bz1(chatActivityEnterView, (byte) 25);
                    rx1Var3.presentFragment(ey9Var);
                    return;
                }
                return;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                rx1 rx1Var4 = chatActivityEnterView.H3;
                if (rx1Var4 != null) {
                    rx1Var4.showDialog(new w19((e) rx1Var4, 43, true));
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
                p02 p02Var3 = chatActivityEnterView.I0;
                if (p02Var3 != null) {
                    p02Var3.setText("");
                    return;
                }
                return;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                p02 p02Var4 = chatActivityEnterView.I0;
                if (p02Var4 != null) {
                    p02Var4.setText("");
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
                chatActivityEnterView.u0();
                return;
        }
    }
}
