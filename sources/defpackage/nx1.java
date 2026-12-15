package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public nx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.j(0.0f);
                }
                chatActivityEnterView.requestLayout();
                return;
            case 1:
            case 23:
                chatActivityEnterView.o2();
                return;
            case 2:
                int i2 = ChatActivityEnterView.U7;
                bm.E2(chatActivityEnterView.O);
                return;
            case 3:
                int i3 = ChatActivityEnterView.U7;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.D0().v();
                    return;
                }
                return;
            case 4:
                int i4 = ChatActivityEnterView.U7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                return;
            case 5:
                int i5 = ChatActivityEnterView.U7;
                m41.b0(chatActivityEnterView.E3).T(hi6.M0(2131752686, null)).j();
                return;
            case 6:
                int i6 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.h7 != 0 && !chatActivityEnterView.u1()) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 7:
                int i7 = ChatActivityEnterView.U7;
                az1 az1Var = chatActivityEnterView.F0;
                if (az1Var != null) {
                    az1Var.setText("");
                    return;
                }
                return;
            case 8:
                int i8 = ChatActivityEnterView.U7;
                az1 az1Var2 = chatActivityEnterView.F0;
                if (az1Var2 != null) {
                    az1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 9:
                int i9 = ChatActivityEnterView.U7;
                gw1 gw1Var = chatActivityEnterView.E3;
                if (gw1Var == null || gw1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.f7 = null;
                return;
            case 10:
                int i10 = ChatActivityEnterView.U7;
                bd7 bd7Var = chatActivityEnterView.M0;
                if (bd7Var != null) {
                    bd7Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                bm.g3(new vw1(chatActivityEnterView, (byte) 1), 120L);
                return;
            case 11:
                int i11 = ChatActivityEnterView.U7;
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new ny1(chatActivityEnterView), chatActivityEnterView.K4);
                return;
            case 12:
                int i12 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.E1(true, 2147483646, 0, 0L, true);
                bd7 bd7Var2 = chatActivityEnterView2.M0;
                if (bd7Var2 != null) {
                    bd7Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    return;
                }
                return;
            case 13:
                int i13 = ChatActivityEnterView.U7;
                bd7 bd7Var3 = chatActivityEnterView.M0;
                if (bd7Var3 != null) {
                    bd7Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                bm.g3(new vw1(chatActivityEnterView, (byte) 6), 600L);
                return;
            case 14:
                int i14 = ChatActivityEnterView.U7;
                bd7 bd7Var4 = chatActivityEnterView.M0;
                if (bd7Var4 != null) {
                    bd7Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                qc.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.o2();
                bm.g3(new vw1(chatActivityEnterView, (byte) 2), 320L);
                return;
            case 15:
                int i15 = ChatActivityEnterView.U7;
                gw1 gw1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && gw1Var2 != null) {
                    lj7.s1(chatActivityEnterView.R);
                    boolean z = o21.a;
                    tp9 tp9Var = new tp9(richMessage);
                    tp9Var.e = true;
                    tp9Var.setResourceProvider(chatActivityEnterView.K4);
                    tp9Var.K = gw1Var2;
                    tp9Var.s = gw1Var2.U;
                    tp9Var.w = gw1Var2.a0;
                    tp9Var.M = new nx1(chatActivityEnterView, (byte) 21);
                    tp9Var.L = new nx1(chatActivityEnterView, (byte) 22);
                    gw1Var2.presentFragment(tp9Var);
                    return;
                }
                return;
            case 16:
                int i16 = ChatActivityEnterView.U7;
                gw1 gw1Var3 = chatActivityEnterView.E3;
                if (gw1Var3 != null) {
                    gw1Var3.showDialog(new rt8((e) gw1Var3, 43, true));
                    return;
                }
                return;
            case 17:
                int i17 = ChatActivityEnterView.U7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.Q(true);
                    return;
                }
                return;
            case 18:
                int i18 = ChatActivityEnterView.U7;
                chatActivityEnterView.l2(true, true);
                chatActivityEnterView.W = null;
                return;
            case 19:
                int i19 = ChatActivityEnterView.U7;
                chatActivityEnterView.r1();
                return;
            case 20:
                int i20 = ChatActivityEnterView.U7;
                chatActivityEnterView.z0(false);
                return;
            case 21:
                int i21 = ChatActivityEnterView.U7;
                az1 az1Var3 = chatActivityEnterView.F0;
                if (az1Var3 != null) {
                    az1Var3.setText("");
                    return;
                }
                return;
            case 22:
                int i22 = ChatActivityEnterView.U7;
                az1 az1Var4 = chatActivityEnterView.F0;
                if (az1Var4 != null) {
                    az1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                return;
            case 24:
                int i23 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                return;
            case 25:
                int i24 = ChatActivityEnterView.U7;
                chatActivityEnterView.I();
                return;
            case 26:
                int i25 = ChatActivityEnterView.U7;
                chatActivityEnterView.m();
                return;
            default:
                int i26 = ChatActivityEnterView.U7;
                chatActivityEnterView.s0();
                return;
        }
    }
}
