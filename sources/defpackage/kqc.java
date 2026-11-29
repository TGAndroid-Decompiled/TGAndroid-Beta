package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class kqc implements Runnable {
    public final byte a;
    public final oqc b;

    public kqc(oqc oqcVar, byte b) {
        this.a = b;
        this.b = oqcVar;
    }

    @Override
    public final void run() {
        oqc oqcVar;
        ry ryVar;
        int i;
        byte b = this.a;
        oqc oqcVar2 = this.b;
        switch (b) {
            case 0:
                if (!oqcVar2.R && oqcVar2.W <= 0.0f && (oqcVar = ((wqc) oqcVar2.a.e).L) != null) {
                    hm.B2(oqcVar);
                    return;
                }
                return;
            default:
                if (oqcVar2.f0 == 0) {
                    oqcVar2.f0 = -1;
                    oqcVar2.invalidate();
                    try {
                        oqcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    wqc wqcVar = (wqc) oqcVar2.a.e;
                    String trim = wqcVar.n.trim();
                    if (!trim.isEmpty() && wqcVar.c == 4) {
                        c cVar = wqcVar.b;
                        boolean z = true;
                        pqc pqcVar = new pqc(wqcVar, (byte) 1);
                        oqc oqcVar3 = wqcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.f8;
                        wqb wqbVar = chatActivityEnterView.K4;
                        zv1 zv1Var = chatActivityEnterView.E3;
                        cy1 cy1Var = chatActivityEnterView.K0;
                        if (cy1Var != null && cy1Var.getWidth() > 0) {
                            r87 r87Var = chatActivityEnterView.M0;
                            if (r87Var != null) {
                                r87Var.f(false);
                            }
                            hm.r(chatActivityEnterView.p6);
                            yy1 yy1Var = new yy1(chatActivityEnterView, chatActivityEnterView.getContext(), wqbVar, oqcVar3);
                            chatActivityEnterView.M0 = yy1Var;
                            yy1Var.setOnDismissListener(new dx1(chatActivityEnterView, (byte) 0));
                            if (oqcVar3 != null) {
                                ryVar = new ry(oqcVar3);
                            } else {
                                ryVar = null;
                            }
                            boolean[] zArr = new boolean[1];
                            if (ryVar != null) {
                                r87 r87Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = ryVar;
                                obj.b = new float[4];
                                r87Var2.m0 = obj;
                                r87Var2.n0 = ryVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ye7.t1(chatActivityEnterView.R).z1(chatActivityEnterView.F3);
                            tL_message.from_id = ye7.t1(chatActivityEnterView.R).z1(aec.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            s67.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(iu6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            s67 s67Var = chatActivityEnterView.I3;
                            if (s67Var != null && !s67Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                s67 s67Var2 = chatActivityEnterView.J3;
                                if (s67Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = s67Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            s67 s67Var3 = new s67(chatActivityEnterView.R, tL_message, false, false);
                            s67 s67Var4 = chatActivityEnterView.I3;
                            if (s67Var4 != null && !s67Var4.p) {
                                s67Var3.C = s67Var4;
                            }
                            s67Var3.B0 = true;
                            s67Var3.W2 = Boolean.TRUE;
                            s67Var3.D = 0;
                            s67Var3.n0(null);
                            s67Var3.w1 = true;
                            chatActivityEnterView.M0.r(te4.t(s67Var3));
                            ex1 ex1Var = new ex1(chatActivityEnterView, zArr, pqcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(cy1Var, true, new l81(ex1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(zv1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.w7);
                            }
                            bw5 G = bw5.G(chatActivityEnterView, wqbVar, cy1Var);
                            if (zv1Var == null || !nec.D(zv1Var.i())) {
                                z = false;
                            }
                            if (zv1Var != null && zv1Var.M4()) {
                                if (z) {
                                    i = 2131745210;
                                } else {
                                    i = 2131745555;
                                }
                                G.b(2131232083, nd6.M0(i, null), new vj1(chatActivityEnterView, ex1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                G.b(2131231513, nd6.M0(2131745279, null), new zo1(ex1Var, (byte) 13), false);
                            }
                            G.Z();
                            chatActivityEnterView.M0.q(G);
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
