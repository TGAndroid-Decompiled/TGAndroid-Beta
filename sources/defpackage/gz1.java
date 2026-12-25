package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gz1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public gz1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                o12 o12Var = chatActivityEnterView.Y0;
                if (o12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        o12Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                wx1 wx1Var = chatActivityEnterView.H3;
                if (wx1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.J2(wx1Var.e, wx1Var.y8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.S2();
                return;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                y12 y12Var = chatActivityEnterView.R3;
                if (y12Var != null) {
                    y12Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 4:
            case 26:
                chatActivityEnterView.x2();
                return;
            case 5:
                float f5 = ChatActivityEnterView.s9;
                cn.F2(chatActivityEnterView.R);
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
                b61.b0(chatActivityEnterView.H3).T(uo6.M0(2131752654, null)).j();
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
                u02 u02Var = chatActivityEnterView.I0;
                if (u02Var != null) {
                    u02Var.setText("");
                    return;
                }
                return;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                u02 u02Var2 = chatActivityEnterView.I0;
                if (u02Var2 != null) {
                    u02Var2.setText("");
                }
                chatActivityEnterView.R(true);
                return;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                wx1 wx1Var2 = chatActivityEnterView.H3;
                if (wx1Var2 == null || wx1Var2.isLastFragment()) {
                    chatActivityEnterView.W();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                qj7 qj7Var = chatActivityEnterView.P0;
                if (qj7Var != null) {
                    qj7Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                cn.h3(new ky1(chatActivityEnterView, (byte) 2), 120L);
                return;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new h02(chatActivityEnterView), chatActivityEnterView.N4);
                return;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.L1(true, 2147483646, 0, 0L, true);
                qj7 qj7Var2 = chatActivityEnterView2.P0;
                if (qj7Var2 != null) {
                    qj7Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                qj7 qj7Var3 = chatActivityEnterView.P0;
                if (qj7Var3 != null) {
                    qj7Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                cn.h3(new ky1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                qj7 qj7Var4 = chatActivityEnterView.P0;
                if (qj7Var4 != null) {
                    qj7Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                sd.e(chatActivityEnterView.U, chatActivityEnterView.n(), null);
                chatActivityEnterView.x2();
                cn.h3(new ky1(chatActivityEnterView, (byte) 3), 320L);
                return;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                wx1 wx1Var3 = chatActivityEnterView.H3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.w2;
                if (richMessage != null && chatActivityEnterView.I0 != null && wx1Var3 != null) {
                    cq7.w1(chatActivityEnterView.U);
                    boolean z = e41.a;
                    kx9 kx9Var = new kx9(richMessage);
                    kx9Var.e = true;
                    kx9Var.setResourceProvider(chatActivityEnterView.N4);
                    kx9Var.N = wx1Var3;
                    kx9Var.s = wx1Var3.Y;
                    kx9Var.w = wx1Var3.e0;
                    kx9Var.P = new gz1(chatActivityEnterView, (byte) 24);
                    kx9Var.O = new gz1(chatActivityEnterView, (byte) 25);
                    wx1Var3.presentFragment(kx9Var);
                    return;
                }
                return;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                wx1 wx1Var4 = chatActivityEnterView.H3;
                if (wx1Var4 != null) {
                    wx1Var4.showDialog(new a19((e) wx1Var4, 43, true));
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
                u02 u02Var3 = chatActivityEnterView.I0;
                if (u02Var3 != null) {
                    u02Var3.setText("");
                    return;
                }
                return;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                u02 u02Var4 = chatActivityEnterView.I0;
                if (u02Var4 != null) {
                    u02Var4.setText("");
                }
                chatActivityEnterView.R(true);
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
                chatActivityEnterView.t0();
                return;
        }
    }
}
