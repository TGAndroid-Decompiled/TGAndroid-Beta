package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class eof implements Runnable {
    public final byte a;
    public final iof b;

    public eof(iof iofVar, byte b) {
        this.a = b;
        this.b = iofVar;
    }

    @Override
    public final void run() {
        iof iofVar;
        cz czVar;
        int i;
        byte b = this.a;
        iof iofVar2 = this.b;
        switch (b) {
            case 0:
                if (!iofVar2.T && iofVar2.b0 <= 0.0f && (iofVar = ((sof) iofVar2.a.e).R) != null) {
                    nm.F2(iofVar);
                    return;
                }
                return;
            default:
                if (iofVar2.h0 == 8) {
                    iofVar2.h0 = -1;
                    iofVar2.invalidate();
                    try {
                        iofVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    sof sofVar = (sof) iofVar2.a.e;
                    String trim = sofVar.n.trim();
                    if (!trim.isEmpty() && sofVar.c == 4) {
                        c cVar = sofVar.b;
                        jof jofVar = new jof(sofVar, (byte) 4);
                        iof iofVar3 = sofVar.R;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        float f = ChatActivityEnterView.s9;
                        ule uleVar = chatActivityEnterView.N4;
                        yv1 yv1Var = chatActivityEnterView.H3;
                        dy1 dy1Var = chatActivityEnterView.N0;
                        if (dy1Var != null && dy1Var.getWidth() > 0) {
                            be7 be7Var = chatActivityEnterView.P0;
                            if (be7Var != null) {
                                be7Var.f(false);
                            }
                            nm.r(chatActivityEnterView.r6);
                            az1 az1Var = new az1(chatActivityEnterView, chatActivityEnterView.getContext(), uleVar, iofVar3);
                            chatActivityEnterView.P0 = az1Var;
                            az1Var.setOnDismissListener(new dx1(chatActivityEnterView, (byte) 0));
                            if (iofVar3 != null) {
                                czVar = new cz(iofVar3);
                            } else {
                                czVar = null;
                            }
                            boolean z = true;
                            boolean[] zArr = new boolean[1];
                            if (czVar != null) {
                                be7 be7Var2 = chatActivityEnterView.P0;
                                be7Var2.p0 = new tm4(zArr, czVar);
                                be7Var2.q0 = czVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = mk7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                            tL_message.from_id = mk7.w1(chatActivityEnterView.U).C1(t9f.h(chatActivityEnterView.U).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            dc7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(zz6.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            dc7 dc7Var = chatActivityEnterView.L3;
                            if (dc7Var != null && !dc7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                dc7 dc7Var2 = chatActivityEnterView.M3;
                                if (dc7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = dc7Var2.j1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.j1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            dc7 dc7Var3 = new dc7(chatActivityEnterView.U, tL_message, false, false);
                            dc7 dc7Var4 = chatActivityEnterView.L3;
                            if (dc7Var4 != null && !dc7Var4.p) {
                                dc7Var3.C = dc7Var4;
                            }
                            dc7Var3.B0 = true;
                            dc7Var3.d3 = Boolean.TRUE;
                            dc7Var3.D = 0;
                            dc7Var3.o0(null);
                            dc7Var3.w1 = true;
                            chatActivityEnterView.P0.r(zt6.t(dc7Var3));
                            ex1 ex1Var = new ex1(chatActivityEnterView, zArr, jofVar, trim, (byte) 0);
                            chatActivityEnterView.P0.s(dy1Var, true, new p81(ex1Var, (byte) 12));
                            if (chatActivityEnterView.I3 >= 0) {
                                chatActivityEnterView.P0.a(yv1Var);
                                chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                            }
                            h16 I = h16.I(chatActivityEnterView, uleVar, dy1Var);
                            if (yv1Var == null || !faf.D(yv1Var.i())) {
                                z = false;
                            }
                            if (yv1Var != null && yv1Var.T4()) {
                                if (z) {
                                    i = 2131745037;
                                } else {
                                    i = 2131745388;
                                }
                                I.b(2131232092, fj6.M0(i, null), new oj1(chatActivityEnterView, ex1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.e())) {
                                I.b(2131231518, fj6.M0(2131745106, null), new jp1(ex1Var, (byte) 14), false);
                            }
                            I.b0();
                            chatActivityEnterView.P0.q(I);
                            chatActivityEnterView.P0.show();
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
