package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class jtc implements Runnable {
    public final byte a;
    public final ntc b;

    public jtc(ntc ntcVar, byte b) {
        this.a = b;
        this.b = ntcVar;
    }

    @Override
    public final void run() {
        ntc ntcVar;
        dy dyVar;
        int i;
        byte b = this.a;
        ntc ntcVar2 = this.b;
        switch (b) {
            case 0:
                if (!ntcVar2.R && ntcVar2.W <= 0.0f && (ntcVar = ((vtc) ntcVar2.a.e).L) != null) {
                    ol.C2(ntcVar);
                    return;
                }
                return;
            default:
                if (ntcVar2.f0 == 0) {
                    ntcVar2.f0 = -1;
                    ntcVar2.invalidate();
                    try {
                        ntcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    vtc vtcVar = (vtc) ntcVar2.a.e;
                    String trim = vtcVar.n.trim();
                    if (!trim.isEmpty() && vtcVar.c == 4) {
                        c cVar = vtcVar.b;
                        otc otcVar = new otc(vtcVar, (byte) 3);
                        ntc ntcVar3 = vtcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.Y7;
                        rtb rtbVar = chatActivityEnterView.K4;
                        bw1 bw1Var = chatActivityEnterView.E3;
                        dy1 dy1Var = chatActivityEnterView.K0;
                        if (dy1Var != null && dy1Var.getWidth() > 0) {
                            sa7 sa7Var = chatActivityEnterView.M0;
                            if (sa7Var != null) {
                                sa7Var.f(false);
                            }
                            ol.r(chatActivityEnterView.q6);
                            az1 az1Var = new az1(chatActivityEnterView, chatActivityEnterView.getContext(), rtbVar, ntcVar3);
                            chatActivityEnterView.M0 = az1Var;
                            az1Var.setOnDismissListener(new cx1(chatActivityEnterView, (byte) 0));
                            if (ntcVar3 != null) {
                                dyVar = new dy(ntcVar3);
                            } else {
                                dyVar = null;
                            }
                            boolean z = true;
                            dy dyVar2 = dyVar;
                            boolean[] zArr = new boolean[1];
                            if (dyVar2 != null) {
                                sa7 sa7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = dyVar2;
                                obj.b = new float[4];
                                sa7Var2.m0 = obj;
                                sa7Var2.n0 = dyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = yg7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = yg7.s1(chatActivityEnterView.R).y1(xgc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            s87.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(gw6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            s87 s87Var = chatActivityEnterView.I3;
                            if (s87Var != null && !s87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                s87 s87Var2 = chatActivityEnterView.J3;
                                if (s87Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = s87Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            s87 s87Var3 = new s87(chatActivityEnterView.R, tL_message, false, false);
                            s87 s87Var4 = chatActivityEnterView.I3;
                            if (s87Var4 != null && !s87Var4.p) {
                                s87Var3.C = s87Var4;
                            }
                            s87Var3.B0 = true;
                            s87Var3.W2 = Boolean.TRUE;
                            s87Var3.D = 0;
                            s87Var3.n0(null);
                            s87Var3.w1 = true;
                            chatActivityEnterView.M0.r(ig4.t(s87Var3));
                            dx1 dx1Var = new dx1(chatActivityEnterView, zArr, otcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(dy1Var, true, new r91(dx1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(bw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.p7);
                            }
                            by5 I = by5.I(chatActivityEnterView, rtbVar, dy1Var);
                            if (bw1Var == null || !lhc.D(bw1Var.i())) {
                                z = false;
                            }
                            if (bw1Var != null && bw1Var.M4()) {
                                if (z) {
                                    i = 2131745229;
                                } else {
                                    i = 2131745574;
                                }
                                I.b(2131232085, of6.M0(i, null), new kk1(chatActivityEnterView, dx1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, of6.M0(2131745298, null), new ap1(dx1Var, (byte) 13), false);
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
