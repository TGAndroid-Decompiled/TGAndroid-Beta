package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public iw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                az1 az1Var = chatActivityEnterView.O3;
                if (az1Var != null) {
                    az1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
            case 23:
                chatActivityEnterView.q2();
                return;
            case 2:
                int i2 = ChatActivityEnterView.X7;
                hl.C2(chatActivityEnterView.O);
                return;
            case 3:
                int i3 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.E0().u();
                    return;
                }
                return;
            case 4:
                int i4 = ChatActivityEnterView.X7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.p1();
                return;
            case 5:
                int i5 = ChatActivityEnterView.X7;
                e31.b0(chatActivityEnterView.E3).T(xd6.M0(2131752684, null)).j();
                return;
            case 6:
                int i6 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.k7 != 0 && !chatActivityEnterView.v1()) {
                    chatActivityEnterView.P(true);
                    return;
                }
                return;
            case 7:
                int i7 = ChatActivityEnterView.X7;
                wx1 wx1Var = chatActivityEnterView.F0;
                if (wx1Var != null) {
                    wx1Var.setText("");
                    return;
                }
                return;
            case 8:
                int i8 = ChatActivityEnterView.X7;
                wx1 wx1Var2 = chatActivityEnterView.F0;
                if (wx1Var2 != null) {
                    wx1Var2.setText("");
                }
                chatActivityEnterView.P(true);
                return;
            case 9:
                int i9 = ChatActivityEnterView.X7;
                cv1 cv1Var = chatActivityEnterView.E3;
                if (cv1Var == null || cv1Var.isLastFragment()) {
                    chatActivityEnterView.U();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 10:
                int i10 = ChatActivityEnterView.X7;
                z87 z87Var = chatActivityEnterView.M0;
                if (z87Var != null) {
                    z87Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                hl.e3(new pv1(chatActivityEnterView, (byte) 1), 120L);
                return;
            case 11:
                int i11 = ChatActivityEnterView.X7;
                jj.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new ix1(chatActivityEnterView), chatActivityEnterView.K4);
                return;
            case 12:
                int i12 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.F1(true, 2147483646, 0, 0L, true);
                z87 z87Var2 = chatActivityEnterView2.M0;
                if (z87Var2 != null) {
                    z87Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
            case 13:
                int i13 = ChatActivityEnterView.X7;
                z87 z87Var3 = chatActivityEnterView.M0;
                if (z87Var3 != null) {
                    z87Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                hl.e3(new pv1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 14:
                int i14 = ChatActivityEnterView.X7;
                z87 z87Var4 = chatActivityEnterView.M0;
                if (z87Var4 != null) {
                    z87Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                fc.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.q2();
                hl.e3(new pv1(chatActivityEnterView, (byte) 2), 320L);
                return;
            case 15:
                int i15 = ChatActivityEnterView.X7;
                cv1 cv1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && cv1Var2 != null) {
                    ef7.s1(chatActivityEnterView.R);
                    boolean z = g11.a;
                    nk9 nk9Var = new nk9(richMessage);
                    nk9Var.e = true;
                    nk9Var.setResourceProvider(chatActivityEnterView.K4);
                    nk9Var.K = cv1Var2;
                    nk9Var.s = cv1Var2.U;
                    nk9Var.w = cv1Var2.a0;
                    nk9Var.M = new iw1(chatActivityEnterView, (byte) 21);
                    nk9Var.L = new iw1(chatActivityEnterView, (byte) 22);
                    cv1Var2.presentFragment(nk9Var);
                    return;
                }
                return;
            case 16:
                int i16 = ChatActivityEnterView.X7;
                cv1 cv1Var3 = chatActivityEnterView.E3;
                if (cv1Var3 != null) {
                    cv1Var3.showDialog(new io8((e) cv1Var3, 43, true));
                    return;
                }
                return;
            case 17:
                int i17 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.P(true);
                    return;
                }
                return;
            case 18:
                int i18 = ChatActivityEnterView.X7;
                chatActivityEnterView.n2(true, true);
                chatActivityEnterView.W = null;
                return;
            case 19:
                int i19 = ChatActivityEnterView.X7;
                chatActivityEnterView.s1();
                return;
            case 20:
                int i20 = ChatActivityEnterView.X7;
                chatActivityEnterView.A0(false);
                return;
            case 21:
                int i21 = ChatActivityEnterView.X7;
                wx1 wx1Var3 = chatActivityEnterView.F0;
                if (wx1Var3 != null) {
                    wx1Var3.setText("");
                    return;
                }
                return;
            case 22:
                int i22 = ChatActivityEnterView.X7;
                wx1 wx1Var4 = chatActivityEnterView.F0;
                if (wx1Var4 != null) {
                    wx1Var4.setText("");
                }
                chatActivityEnterView.P(true);
                return;
            case 24:
                int i23 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                return;
            case 25:
                int i24 = ChatActivityEnterView.X7;
                chatActivityEnterView.H();
                return;
            case 26:
                int i25 = ChatActivityEnterView.X7;
                chatActivityEnterView.m();
                return;
            default:
                int i26 = ChatActivityEnterView.X7;
                chatActivityEnterView.t0();
                return;
        }
    }
}
