package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ix1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public ix1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                a02 a02Var = chatActivityEnterView.O3;
                if (a02Var != null) {
                    a02Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
            case 23:
                chatActivityEnterView.p2();
                return;
            case 2:
                int i2 = ChatActivityEnterView.Y7;
                pl.D2(chatActivityEnterView.O);
                return;
            case 3:
                int i3 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.D0().t();
                    return;
                }
                return;
            case 4:
                int i4 = ChatActivityEnterView.Y7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                return;
            case 5:
                int i5 = ChatActivityEnterView.Y7;
                c41.b0(chatActivityEnterView.E3).T(qf6.M0(2131752684, null)).j();
                return;
            case 6:
                int i6 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.l7 != 0 && !chatActivityEnterView.u1()) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 7:
                int i7 = ChatActivityEnterView.Y7;
                wy1 wy1Var = chatActivityEnterView.F0;
                if (wy1Var != null) {
                    wy1Var.setText("");
                    return;
                }
                return;
            case 8:
                int i8 = ChatActivityEnterView.Y7;
                wy1 wy1Var2 = chatActivityEnterView.F0;
                if (wy1Var2 != null) {
                    wy1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 9:
                int i9 = ChatActivityEnterView.Y7;
                cw1 cw1Var = chatActivityEnterView.E3;
                if (cw1Var == null || cw1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.j7 = null;
                return;
            case 10:
                int i10 = ChatActivityEnterView.Y7;
                ua7 ua7Var = chatActivityEnterView.M0;
                if (ua7Var != null) {
                    ua7Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                pl.f3(new pw1(chatActivityEnterView, (byte) 1), 120L);
                return;
            case 11:
                int i11 = ChatActivityEnterView.Y7;
                rj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new iy1(chatActivityEnterView), chatActivityEnterView.K4);
                return;
            case 12:
                int i12 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.E1(true, 2147483646, 0, 0L, true);
                ua7 ua7Var2 = chatActivityEnterView2.M0;
                if (ua7Var2 != null) {
                    ua7Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
            case 13:
                int i13 = ChatActivityEnterView.Y7;
                ua7 ua7Var3 = chatActivityEnterView.M0;
                if (ua7Var3 != null) {
                    ua7Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                pl.f3(new pw1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 14:
                int i14 = ChatActivityEnterView.Y7;
                ua7 ua7Var4 = chatActivityEnterView.M0;
                if (ua7Var4 != null) {
                    ua7Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                nc.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.p2();
                pl.f3(new pw1(chatActivityEnterView, (byte) 2), 320L);
                return;
            case 15:
                int i15 = ChatActivityEnterView.Y7;
                cw1 cw1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && cw1Var2 != null) {
                    ah7.s1(chatActivityEnterView.R);
                    boolean z = e21.a;
                    hm9 hm9Var = new hm9(richMessage);
                    hm9Var.e = true;
                    hm9Var.setResourceProvider(chatActivityEnterView.K4);
                    hm9Var.K = cw1Var2;
                    hm9Var.s = cw1Var2.U;
                    hm9Var.w = cw1Var2.a0;
                    hm9Var.M = new ix1(chatActivityEnterView, (byte) 21);
                    hm9Var.L = new ix1(chatActivityEnterView, (byte) 22);
                    cw1Var2.presentFragment(hm9Var);
                    return;
                }
                return;
            case 16:
                int i16 = ChatActivityEnterView.Y7;
                cw1 cw1Var3 = chatActivityEnterView.E3;
                if (cw1Var3 != null) {
                    cw1Var3.showDialog(new dq8((e) cw1Var3, 43, true));
                    return;
                }
                return;
            case 17:
                int i17 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 18:
                int i18 = ChatActivityEnterView.Y7;
                chatActivityEnterView.m2(true, true);
                chatActivityEnterView.W = null;
                return;
            case 19:
                int i19 = ChatActivityEnterView.Y7;
                chatActivityEnterView.r1();
                return;
            case 20:
                int i20 = ChatActivityEnterView.Y7;
                chatActivityEnterView.z0(false);
                return;
            case 21:
                int i21 = ChatActivityEnterView.Y7;
                wy1 wy1Var3 = chatActivityEnterView.F0;
                if (wy1Var3 != null) {
                    wy1Var3.setText("");
                    return;
                }
                return;
            case 22:
                int i22 = ChatActivityEnterView.Y7;
                wy1 wy1Var4 = chatActivityEnterView.F0;
                if (wy1Var4 != null) {
                    wy1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 24:
                int i23 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                return;
            case 25:
                int i24 = ChatActivityEnterView.Y7;
                chatActivityEnterView.I();
                return;
            case 26:
                int i25 = ChatActivityEnterView.Y7;
                chatActivityEnterView.m();
                return;
            default:
                int i26 = ChatActivityEnterView.Y7;
                chatActivityEnterView.s0();
                return;
        }
    }
}
