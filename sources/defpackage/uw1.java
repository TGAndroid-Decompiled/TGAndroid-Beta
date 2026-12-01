package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uw1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public uw1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                mz1 mz1Var = chatActivityEnterView.O3;
                if (mz1Var != null) {
                    mz1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
            case 23:
                chatActivityEnterView.q2();
                return;
            case 2:
                int i2 = ChatActivityEnterView.X7;
                gl.C2(chatActivityEnterView.O);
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
                p31.b0(chatActivityEnterView.E3).T(ve6.M0(2131752684, null)).j();
                return;
            case 6:
                int i6 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.k7 != 0 && !chatActivityEnterView.v1()) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 7:
                int i7 = ChatActivityEnterView.X7;
                iy1 iy1Var = chatActivityEnterView.F0;
                if (iy1Var != null) {
                    iy1Var.setText("");
                    return;
                }
                return;
            case 8:
                int i8 = ChatActivityEnterView.X7;
                iy1 iy1Var2 = chatActivityEnterView.F0;
                if (iy1Var2 != null) {
                    iy1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 9:
                int i9 = ChatActivityEnterView.X7;
                ov1 ov1Var = chatActivityEnterView.E3;
                if (ov1Var == null || ov1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 10:
                int i10 = ChatActivityEnterView.X7;
                aa7 aa7Var = chatActivityEnterView.M0;
                if (aa7Var != null) {
                    aa7Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                gl.e3(new bw1(chatActivityEnterView, (byte) 1), 120L);
                return;
            case 11:
                int i11 = ChatActivityEnterView.X7;
                ij.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new ux1(chatActivityEnterView), chatActivityEnterView.K4);
                return;
            case 12:
                int i12 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.F1(true, 2147483646, 0, 0L, true);
                aa7 aa7Var2 = chatActivityEnterView2.M0;
                if (aa7Var2 != null) {
                    aa7Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
            case 13:
                int i13 = ChatActivityEnterView.X7;
                aa7 aa7Var3 = chatActivityEnterView.M0;
                if (aa7Var3 != null) {
                    aa7Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                gl.e3(new bw1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 14:
                int i14 = ChatActivityEnterView.X7;
                aa7 aa7Var4 = chatActivityEnterView.M0;
                if (aa7Var4 != null) {
                    aa7Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                ec.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.q2();
                gl.e3(new bw1(chatActivityEnterView, (byte) 2), 320L);
                return;
            case 15:
                int i15 = ChatActivityEnterView.X7;
                ov1 ov1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && ov1Var2 != null) {
                    fg7.s1(chatActivityEnterView.R);
                    boolean z = r11.a;
                    ql9 ql9Var = new ql9(richMessage);
                    ql9Var.e = true;
                    ql9Var.setResourceProvider(chatActivityEnterView.K4);
                    ql9Var.K = ov1Var2;
                    ql9Var.s = ov1Var2.U;
                    ql9Var.w = ov1Var2.a0;
                    ql9Var.M = new uw1(chatActivityEnterView, (byte) 21);
                    ql9Var.L = new uw1(chatActivityEnterView, (byte) 22);
                    ov1Var2.presentFragment(ql9Var);
                    return;
                }
                return;
            case 16:
                int i16 = ChatActivityEnterView.X7;
                ov1 ov1Var3 = chatActivityEnterView.E3;
                if (ov1Var3 != null) {
                    ov1Var3.showDialog(new np8((e) ov1Var3, 43, true));
                    return;
                }
                return;
            case 17:
                int i17 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.Q(true);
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
                iy1 iy1Var3 = chatActivityEnterView.F0;
                if (iy1Var3 != null) {
                    iy1Var3.setText("");
                    return;
                }
                return;
            case 22:
                int i22 = ChatActivityEnterView.X7;
                iy1 iy1Var4 = chatActivityEnterView.F0;
                if (iy1Var4 != null) {
                    iy1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 24:
                int i23 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                return;
            case 25:
                int i24 = ChatActivityEnterView.X7;
                chatActivityEnterView.I();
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
