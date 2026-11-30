package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class krc implements Runnable {
    public final byte a;
    public final orc b;

    public krc(orc orcVar, byte b) {
        this.a = b;
        this.b = orcVar;
    }

    @Override
    public final void run() {
        orc orcVar;
        qx qxVar;
        int i;
        byte b = this.a;
        orc orcVar2 = this.b;
        switch (b) {
            case 0:
                if (!orcVar2.R && orcVar2.W <= 0.0f && (orcVar = ((wrc) orcVar2.a.e).L) != null) {
                    hl.C2(orcVar);
                    return;
                }
                return;
            default:
                if (orcVar2.f0 == 0) {
                    orcVar2.f0 = -1;
                    orcVar2.invalidate();
                    try {
                        orcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    wrc wrcVar = (wrc) orcVar2.a.e;
                    String trim = wrcVar.n.trim();
                    if (!trim.isEmpty() && wrcVar.c == 4) {
                        c cVar = wrcVar.b;
                        boolean z = true;
                        prc prcVar = new prc(wrcVar, (byte) 1);
                        orc orcVar3 = wrcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.X7;
                        trb trbVar = chatActivityEnterView.K4;
                        cv1 cv1Var = chatActivityEnterView.E3;
                        ex1 ex1Var = chatActivityEnterView.K0;
                        if (ex1Var != null && ex1Var.getWidth() > 0) {
                            z87 z87Var = chatActivityEnterView.M0;
                            if (z87Var != null) {
                                z87Var.f(false);
                            }
                            hl.r(chatActivityEnterView.p6);
                            by1 by1Var = new by1(chatActivityEnterView, chatActivityEnterView.getContext(), trbVar, orcVar3);
                            chatActivityEnterView.M0 = by1Var;
                            by1Var.setOnDismissListener(new dw1(chatActivityEnterView, (byte) 0));
                            if (orcVar3 != null) {
                                qxVar = new qx(orcVar3);
                            } else {
                                qxVar = null;
                            }
                            boolean[] zArr = new boolean[1];
                            if (qxVar != null) {
                                z87 z87Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = qxVar;
                                obj.b = new float[4];
                                z87Var2.m0 = obj;
                                z87Var2.n0 = qxVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ef7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = ef7.s1(chatActivityEnterView.R).y1(wec.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            a77.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(qu6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            a77 a77Var = chatActivityEnterView.I3;
                            if (a77Var != null && !a77Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                a77 a77Var2 = chatActivityEnterView.J3;
                                if (a77Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = a77Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            a77 a77Var3 = new a77(chatActivityEnterView.R, tL_message, false, false);
                            a77 a77Var4 = chatActivityEnterView.I3;
                            if (a77Var4 != null && !a77Var4.p) {
                                a77Var3.C = a77Var4;
                            }
                            a77Var3.B0 = true;
                            a77Var3.W2 = Boolean.TRUE;
                            a77Var3.D = 0;
                            a77Var3.n0(null);
                            a77Var3.w1 = true;
                            chatActivityEnterView.M0.r(se4.u(a77Var3));
                            ew1 ew1Var = new ew1(chatActivityEnterView, zArr, prcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(ex1Var, true, new t81(ew1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(cv1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.o7);
                            }
                            jw5 I = jw5.I(chatActivityEnterView, trbVar, ex1Var);
                            if (cv1Var == null || !jfc.D(cv1Var.i())) {
                                z = false;
                            }
                            if (cv1Var != null && cv1Var.L4()) {
                                if (z) {
                                    i = 2131745234;
                                } else {
                                    i = 2131745579;
                                }
                                I.b(2131232085, xd6.M0(i, null), new lj1(chatActivityEnterView, ew1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, xd6.M0(2131745303, null), new io1(ew1Var, (byte) 11), false);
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
