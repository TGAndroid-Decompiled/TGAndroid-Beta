package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class aqc implements Runnable {
    public final byte a;
    public final eqc b;

    public aqc(eqc eqcVar, byte b) {
        this.a = b;
        this.b = eqcVar;
    }

    @Override
    public final void run() {
        eqc eqcVar;
        qx qxVar;
        int i;
        byte b = this.a;
        eqc eqcVar2 = this.b;
        switch (b) {
            case 0:
                if (!eqcVar2.R && eqcVar2.W <= 0.0f && (eqcVar = ((mqc) eqcVar2.a.e).L) != null) {
                    gl.C2(eqcVar);
                    return;
                }
                return;
            default:
                if (eqcVar2.f0 == 0) {
                    eqcVar2.f0 = -1;
                    eqcVar2.invalidate();
                    try {
                        eqcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    mqc mqcVar = (mqc) eqcVar2.a.e;
                    String trim = mqcVar.n.trim();
                    if (!trim.isEmpty() && mqcVar.c == 4) {
                        c cVar = mqcVar.b;
                        boolean z = true;
                        fqc fqcVar = new fqc(mqcVar, (byte) 1);
                        eqc eqcVar3 = mqcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.X7;
                        kqb kqbVar = chatActivityEnterView.K4;
                        cv1 cv1Var = chatActivityEnterView.E3;
                        ex1 ex1Var = chatActivityEnterView.K0;
                        if (ex1Var != null && ex1Var.getWidth() > 0) {
                            x77 x77Var = chatActivityEnterView.M0;
                            if (x77Var != null) {
                                x77Var.f(false);
                            }
                            gl.r(chatActivityEnterView.p6);
                            by1 by1Var = new by1(chatActivityEnterView, chatActivityEnterView.getContext(), kqbVar, eqcVar3);
                            chatActivityEnterView.M0 = by1Var;
                            by1Var.setOnDismissListener(new dw1(chatActivityEnterView, (byte) 0));
                            if (eqcVar3 != null) {
                                qxVar = new qx(eqcVar3);
                            } else {
                                qxVar = null;
                            }
                            boolean[] zArr = new boolean[1];
                            if (qxVar != null) {
                                x77 x77Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = qxVar;
                                obj.b = new float[4];
                                x77Var2.m0 = obj;
                                x77Var2.n0 = qxVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ce7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = ce7.s1(chatActivityEnterView.R).y1(pdc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            y57.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(ot6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            y57 y57Var = chatActivityEnterView.I3;
                            if (y57Var != null && !y57Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                y57 y57Var2 = chatActivityEnterView.J3;
                                if (y57Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = y57Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            y57 y57Var3 = new y57(chatActivityEnterView.R, tL_message, false, false);
                            y57 y57Var4 = chatActivityEnterView.I3;
                            if (y57Var4 != null && !y57Var4.p) {
                                y57Var3.C = y57Var4;
                            }
                            y57Var3.B0 = true;
                            y57Var3.W2 = Boolean.TRUE;
                            y57Var3.D = 0;
                            y57Var3.n0(null);
                            y57Var3.w1 = true;
                            chatActivityEnterView.M0.r(me4.t(y57Var3));
                            ew1 ew1Var = new ew1(chatActivityEnterView, zArr, fqcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(ex1Var, true, new t81(ew1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(cv1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.o7);
                            }
                            gv5 I = gv5.I(chatActivityEnterView, kqbVar, ex1Var);
                            if (cv1Var == null || !cec.D(cv1Var.h())) {
                                z = false;
                            }
                            if (cv1Var != null && cv1Var.L4()) {
                                if (z) {
                                    i = 2131745234;
                                } else {
                                    i = 2131745579;
                                }
                                I.b(2131232085, sc6.M0(i, null), new lj1(chatActivityEnterView, ew1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, sc6.M0(2131745303, null), new io1(ew1Var, (byte) 11), false);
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
