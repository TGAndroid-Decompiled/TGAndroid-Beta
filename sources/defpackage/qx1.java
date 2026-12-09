package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public qx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                i02 i02Var = chatActivityEnterView.O3;
                if (i02Var != null) {
                    i02Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
            case 23:
                chatActivityEnterView.o2();
                return;
            case 2:
                int i2 = ChatActivityEnterView.W7;
                bm.E2(chatActivityEnterView.O);
                return;
            case 3:
                int i3 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.D0().t();
                    return;
                }
                return;
            case 4:
                int i4 = ChatActivityEnterView.W7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                return;
            case 5:
                int i5 = ChatActivityEnterView.W7;
                m41.b0(chatActivityEnterView.E3).T(kh6.M0(2131752685, null)).j();
                return;
            case 6:
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.j7 != 0 && !chatActivityEnterView.u1()) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 7:
                int i7 = ChatActivityEnterView.W7;
                ez1 ez1Var = chatActivityEnterView.F0;
                if (ez1Var != null) {
                    ez1Var.setText("");
                    return;
                }
                return;
            case 8:
                int i8 = ChatActivityEnterView.W7;
                ez1 ez1Var2 = chatActivityEnterView.F0;
                if (ez1Var2 != null) {
                    ez1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 9:
                int i9 = ChatActivityEnterView.W7;
                kw1 kw1Var = chatActivityEnterView.E3;
                if (kw1Var == null || kw1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.h7 = null;
                return;
            case 10:
                int i10 = ChatActivityEnterView.W7;
                pc7 pc7Var = chatActivityEnterView.M0;
                if (pc7Var != null) {
                    pc7Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                bm.g3(new xw1(chatActivityEnterView, (byte) 1), 120L);
                return;
            case 11:
                int i11 = ChatActivityEnterView.W7;
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new ry1(chatActivityEnterView), chatActivityEnterView.K4);
                return;
            case 12:
                int i12 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.E1(true, 2147483646, 0, 0L, true);
                pc7 pc7Var2 = chatActivityEnterView2.M0;
                if (pc7Var2 != null) {
                    pc7Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
            case 13:
                int i13 = ChatActivityEnterView.W7;
                pc7 pc7Var3 = chatActivityEnterView.M0;
                if (pc7Var3 != null) {
                    pc7Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                bm.g3(new xw1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 14:
                int i14 = ChatActivityEnterView.W7;
                pc7 pc7Var4 = chatActivityEnterView.M0;
                if (pc7Var4 != null) {
                    pc7Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                qc.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.o2();
                bm.g3(new xw1(chatActivityEnterView, (byte) 2), 320L);
                return;
            case 15:
                int i15 = ChatActivityEnterView.W7;
                kw1 kw1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && kw1Var2 != null) {
                    xi7.s1(chatActivityEnterView.R);
                    boolean z = o21.a;
                    so9 so9Var = new so9(richMessage);
                    so9Var.e = true;
                    so9Var.setResourceProvider(chatActivityEnterView.K4);
                    so9Var.K = kw1Var2;
                    so9Var.s = kw1Var2.U;
                    so9Var.w = kw1Var2.a0;
                    so9Var.M = new qx1(chatActivityEnterView, (byte) 21);
                    so9Var.L = new qx1(chatActivityEnterView, (byte) 22);
                    kw1Var2.presentFragment(so9Var);
                    return;
                }
                return;
            case 16:
                int i16 = ChatActivityEnterView.W7;
                kw1 kw1Var3 = chatActivityEnterView.E3;
                if (kw1Var3 != null) {
                    kw1Var3.showDialog(new ys8((e) kw1Var3, 43, true));
                    return;
                }
                return;
            case 17:
                int i17 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 18:
                int i18 = ChatActivityEnterView.W7;
                chatActivityEnterView.l2(true, true);
                chatActivityEnterView.W = null;
                return;
            case 19:
                int i19 = ChatActivityEnterView.W7;
                chatActivityEnterView.r1();
                return;
            case 20:
                int i20 = ChatActivityEnterView.W7;
                chatActivityEnterView.z0(false);
                return;
            case 21:
                int i21 = ChatActivityEnterView.W7;
                ez1 ez1Var3 = chatActivityEnterView.F0;
                if (ez1Var3 != null) {
                    ez1Var3.setText("");
                    return;
                }
                return;
            case 22:
                int i22 = ChatActivityEnterView.W7;
                ez1 ez1Var4 = chatActivityEnterView.F0;
                if (ez1Var4 != null) {
                    ez1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 24:
                int i23 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                return;
            case 25:
                int i24 = ChatActivityEnterView.W7;
                chatActivityEnterView.I();
                return;
            case 26:
                int i25 = ChatActivityEnterView.W7;
                chatActivityEnterView.m();
                return;
            default:
                int i26 = ChatActivityEnterView.W7;
                chatActivityEnterView.s0();
                return;
        }
    }
}
