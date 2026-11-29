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
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView.P2();
                return;
            case 1:
                int i2 = ChatActivityEnterView.f8;
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 2:
            case 24:
                chatActivityEnterView.u2();
                return;
            case 3:
                int i3 = ChatActivityEnterView.f8;
                hm.B2(chatActivityEnterView.O);
                return;
            case 4:
                int i4 = ChatActivityEnterView.f8;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.E0().u();
                    return;
                }
                return;
            case 5:
                int i5 = ChatActivityEnterView.f8;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.r1();
                return;
            case 6:
                int i6 = ChatActivityEnterView.f8;
                d41.b0(chatActivityEnterView.E3).T(nd6.M0(2131752660, null)).j();
                return;
            case 7:
                int i7 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.s7 != 0 && !chatActivityEnterView.x1()) {
                    chatActivityEnterView.P(true);
                    return;
                }
                return;
            case 8:
                int i8 = ChatActivityEnterView.f8;
                ty1 ty1Var = chatActivityEnterView.F0;
                if (ty1Var != null) {
                    ty1Var.setText("");
                    return;
                }
                return;
            case 9:
                int i9 = ChatActivityEnterView.f8;
                ty1 ty1Var2 = chatActivityEnterView.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setText("");
                }
                chatActivityEnterView.P(true);
                return;
            case 10:
                int i10 = ChatActivityEnterView.f8;
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var == null || zv1Var.isLastFragment()) {
                    chatActivityEnterView.U();
                }
                chatActivityEnterView.i7 = null;
                return;
            case 11:
                int i11 = ChatActivityEnterView.f8;
                r87 r87Var = chatActivityEnterView.M0;
                if (r87Var != null) {
                    r87Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                hm.d3(new ow1(chatActivityEnterView, (byte) 1), 120L);
                return;
            case 12:
                int i12 = ChatActivityEnterView.f8;
                jk.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new gy1(chatActivityEnterView), chatActivityEnterView.K4);
                return;
            case 13:
                int i13 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.H1(true, 2147483646, 0, 0L, true);
                r87 r87Var2 = chatActivityEnterView2.M0;
                if (r87Var2 != null) {
                    r87Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
            case 14:
                int i14 = ChatActivityEnterView.f8;
                r87 r87Var3 = chatActivityEnterView.M0;
                if (r87Var3 != null) {
                    r87Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                hm.d3(new ow1(chatActivityEnterView, (byte) 5), 600L);
                return;
            case 15:
                int i15 = ChatActivityEnterView.f8;
                r87 r87Var4 = chatActivityEnterView.M0;
                if (r87Var4 != null) {
                    r87Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                gd.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.u2();
                hm.d3(new ow1(chatActivityEnterView, (byte) 2), 320L);
                return;
            case 16:
                int i16 = ChatActivityEnterView.f8;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && zv1Var2 != null) {
                    ye7.t1(chatActivityEnterView.R);
                    boolean z = f21.a;
                    qj9 qj9Var = new qj9(richMessage);
                    qj9Var.e = true;
                    qj9Var.setResourceProvider(chatActivityEnterView.K4);
                    qj9Var.K = zv1Var2;
                    qj9Var.s = zv1Var2.U;
                    qj9Var.w = zv1Var2.a0;
                    qj9Var.M = new ix1(chatActivityEnterView, (byte) 22);
                    qj9Var.L = new ix1(chatActivityEnterView, (byte) 23);
                    zv1Var2.presentFragment(qj9Var);
                    return;
                }
                return;
            case 17:
                int i17 = ChatActivityEnterView.f8;
                zv1 zv1Var3 = chatActivityEnterView.E3;
                if (zv1Var3 != null) {
                    zv1Var3.showDialog(new jn8((e) zv1Var3, 43, true));
                    return;
                }
                return;
            case 18:
                int i18 = ChatActivityEnterView.f8;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.P(true);
                    return;
                }
                return;
            case 19:
                int i19 = ChatActivityEnterView.f8;
                chatActivityEnterView.p2(true, true);
                chatActivityEnterView.W = null;
                return;
            case 20:
                int i20 = ChatActivityEnterView.f8;
                chatActivityEnterView.u1();
                return;
            case 21:
                int i21 = ChatActivityEnterView.f8;
                chatActivityEnterView.A0(false);
                return;
            case 22:
                int i22 = ChatActivityEnterView.f8;
                ty1 ty1Var3 = chatActivityEnterView.F0;
                if (ty1Var3 != null) {
                    ty1Var3.setText("");
                    return;
                }
                return;
            case 23:
                int i23 = ChatActivityEnterView.f8;
                ty1 ty1Var4 = chatActivityEnterView.F0;
                if (ty1Var4 != null) {
                    ty1Var4.setText("");
                }
                chatActivityEnterView.P(true);
                return;
            case 25:
                int i24 = ChatActivityEnterView.f8;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                return;
            case 26:
                int i25 = ChatActivityEnterView.f8;
                chatActivityEnterView.H();
                return;
            case 27:
                int i26 = ChatActivityEnterView.f8;
                chatActivityEnterView.m();
                return;
            default:
                int i27 = ChatActivityEnterView.f8;
                chatActivityEnterView.t0();
                return;
        }
    }
}
