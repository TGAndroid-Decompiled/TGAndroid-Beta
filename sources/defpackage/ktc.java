package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class ktc implements Runnable {
    public final byte a;
    public final otc b;

    public ktc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override
    public final void run() {
        otc otcVar;
        ey eyVar;
        int i;
        byte b = this.a;
        otc otcVar2 = this.b;
        switch (b) {
            case 0:
                if (!otcVar2.R && otcVar2.W <= 0.0f && (otcVar = ((wtc) otcVar2.a.e).L) != null) {
                    pl.D2(otcVar);
                    return;
                }
                return;
            default:
                if (otcVar2.f0 == 0) {
                    otcVar2.f0 = -1;
                    otcVar2.invalidate();
                    try {
                        otcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    wtc wtcVar = (wtc) otcVar2.a.e;
                    String trim = wtcVar.n.trim();
                    if (!trim.isEmpty() && wtcVar.c == 4) {
                        c cVar = wtcVar.b;
                        ptc ptcVar = new ptc(wtcVar, (byte) 3);
                        otc otcVar3 = wtcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.Y7;
                        stb stbVar = chatActivityEnterView.K4;
                        cw1 cw1Var = chatActivityEnterView.E3;
                        ey1 ey1Var = chatActivityEnterView.K0;
                        if (ey1Var != null && ey1Var.getWidth() > 0) {
                            ua7 ua7Var = chatActivityEnterView.M0;
                            if (ua7Var != null) {
                                ua7Var.f(false);
                            }
                            pl.r(chatActivityEnterView.q6);
                            bz1 bz1Var = new bz1(chatActivityEnterView, chatActivityEnterView.getContext(), stbVar, otcVar3);
                            chatActivityEnterView.M0 = bz1Var;
                            bz1Var.setOnDismissListener(new dx1(chatActivityEnterView, (byte) 0));
                            if (otcVar3 != null) {
                                eyVar = new ey(otcVar3);
                            } else {
                                eyVar = null;
                            }
                            boolean z = true;
                            ey eyVar2 = eyVar;
                            boolean[] zArr = new boolean[1];
                            if (eyVar2 != null) {
                                ua7 ua7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = eyVar2;
                                obj.b = new float[4];
                                ua7Var2.m0 = obj;
                                ua7Var2.n0 = eyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ah7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = ah7.s1(chatActivityEnterView.R).y1(ygc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            u87.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(iw6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            u87 u87Var = chatActivityEnterView.I3;
                            if (u87Var != null && !u87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                u87 u87Var2 = chatActivityEnterView.J3;
                                if (u87Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = u87Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            u87 u87Var3 = new u87(chatActivityEnterView.R, tL_message, false, false);
                            u87 u87Var4 = chatActivityEnterView.I3;
                            if (u87Var4 != null && !u87Var4.p) {
                                u87Var3.C = u87Var4;
                            }
                            u87Var3.B0 = true;
                            u87Var3.W2 = Boolean.TRUE;
                            u87Var3.D = 0;
                            u87Var3.n0(null);
                            u87Var3.w1 = true;
                            chatActivityEnterView.M0.r(en4.t(u87Var3));
                            ex1 ex1Var = new ex1(chatActivityEnterView, zArr, ptcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(ey1Var, true, new s91(ex1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(cw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.p7);
                            }
                            dy5 I = dy5.I(chatActivityEnterView, stbVar, ey1Var);
                            if (cw1Var == null || !mhc.D(cw1Var.i())) {
                                z = false;
                            }
                            if (cw1Var != null && cw1Var.M4()) {
                                if (z) {
                                    i = 2131745226;
                                } else {
                                    i = 2131745571;
                                }
                                I.b(2131232085, qf6.M0(i, null), new lk1(chatActivityEnterView, ex1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, qf6.M0(2131745295, null), new cp1(ex1Var, (byte) 13), false);
                            }
                            I.b0();
                            chatActivityEnterView.M0.q(I);
                            chatActivityEnterView.M0.show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
