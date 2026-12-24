package defpackage;

import org.telegram.tgnet.tl.TL_iv;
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
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                q12 q12Var = chatActivityEnterView.Y0;
                if (q12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        q12Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    return;
                }
                return;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                yx1 yx1Var = chatActivityEnterView.H3;
                if (yx1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.J2(yx1Var.e, yx1Var.y8);
                    return;
                }
                return;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.R2();
                return;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                a22 a22Var = chatActivityEnterView.R3;
                if (a22Var != null) {
                    a22Var.i(0.0f);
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
                d61.b0(chatActivityEnterView.H3).T(xo6.M0(2131752654, null)).j();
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
                w02 w02Var = chatActivityEnterView.I0;
                if (w02Var != null) {
                    w02Var.setText("");
                    return;
                }
                return;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                w02 w02Var2 = chatActivityEnterView.I0;
                if (w02Var2 != null) {
                    w02Var2.setText("");
                }
                chatActivityEnterView.R(true);
                return;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                yx1 yx1Var2 = chatActivityEnterView.H3;
                if (yx1Var2 == null || yx1Var2.isLastFragment()) {
                    chatActivityEnterView.W();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                fk7 fk7Var = chatActivityEnterView.P0;
                if (fk7Var != null) {
                    fk7Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                cn.h3(new my1(chatActivityEnterView, (byte) 2), 120L);
                return;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new j02(chatActivityEnterView), chatActivityEnterView.N4);
                return;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.L1(true, 2147483646, 0, 0L, true);
                fk7 fk7Var2 = chatActivityEnterView2.P0;
                if (fk7Var2 != null) {
                    fk7Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    return;
                }
                return;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                fk7 fk7Var3 = chatActivityEnterView.P0;
                if (fk7Var3 != null) {
                    fk7Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                cn.h3(new my1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                fk7 fk7Var4 = chatActivityEnterView.P0;
                if (fk7Var4 != null) {
                    fk7Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                sd.e(chatActivityEnterView.U, chatActivityEnterView.n(), null);
                chatActivityEnterView.x2();
                cn.h3(new my1(chatActivityEnterView, (byte) 3), 320L);
                return;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                yx1 yx1Var3 = chatActivityEnterView.H3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.w2;
                if (richMessage != null && chatActivityEnterView.I0 != null && yx1Var3 != null) {
                    pq7.v1(chatActivityEnterView.U);
                    boolean z = g41.a;
                    ly9 ly9Var = new ly9(richMessage);
                    ly9Var.e = true;
                    ly9Var.setResourceProvider(chatActivityEnterView.N4);
                    ly9Var.N = yx1Var3;
                    ly9Var.s = yx1Var3.Y;
                    ly9Var.w = yx1Var3.e0;
                    ly9Var.P = new iz1(chatActivityEnterView, (byte) 24);
                    ly9Var.O = new iz1(chatActivityEnterView, (byte) 25);
                    yx1Var3.presentFragment(ly9Var);
                    return;
                }
                return;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                yx1 yx1Var4 = chatActivityEnterView.H3;
                if (yx1Var4 != null) {
                    yx1Var4.showDialog(new z19((e) yx1Var4, 43, true));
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
                w02 w02Var3 = chatActivityEnterView.I0;
                if (w02Var3 != null) {
                    w02Var3.setText("");
                    return;
                }
                return;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                w02 w02Var4 = chatActivityEnterView.I0;
                if (w02Var4 != null) {
                    w02Var4.setText("");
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
