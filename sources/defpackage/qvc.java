package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class qvc implements Runnable {
    public final byte a;
    public final uvc b;

    public qvc(uvc uvcVar, byte b) {
        this.a = b;
        this.b = uvcVar;
    }

    @Override
    public final void run() {
        uvc uvcVar;
        ny nyVar;
        int i;
        byte b = this.a;
        uvc uvcVar2 = this.b;
        switch (b) {
            case 0:
                if (!uvcVar2.R && uvcVar2.W <= 0.0f && (uvcVar = ((dwc) uvcVar2.a.e).L) != null) {
                    am.E2(uvcVar);
                    return;
                }
                return;
            default:
                if (uvcVar2.f0 == 0) {
                    uvcVar2.f0 = -1;
                    uvcVar2.invalidate();
                    try {
                        uvcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    dwc dwcVar = (dwc) uvcVar2.a.e;
                    String trim = dwcVar.n.trim();
                    if (!trim.isEmpty() && dwcVar.c == 4) {
                        c cVar = dwcVar.b;
                        vvc vvcVar = new vvc(dwcVar, (byte) 3);
                        uvc uvcVar3 = dwcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.W7;
                        ewb ewbVar = chatActivityEnterView.K4;
                        hw1 hw1Var = chatActivityEnterView.E3;
                        jy1 jy1Var = chatActivityEnterView.K0;
                        if (jy1Var != null && jy1Var.getWidth() > 0) {
                            dc7 dc7Var = chatActivityEnterView.M0;
                            if (dc7Var != null) {
                                dc7Var.f(false);
                            }
                            am.r(chatActivityEnterView.o6);
                            fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), ewbVar, uvcVar3);
                            chatActivityEnterView.M0 = fz1Var;
                            fz1Var.setOnDismissListener(new hx1(chatActivityEnterView, (byte) 0));
                            if (uvcVar3 != null) {
                                nyVar = new ny(uvcVar3);
                            } else {
                                nyVar = null;
                            }
                            boolean z = true;
                            ny nyVar2 = nyVar;
                            boolean[] zArr = new boolean[1];
                            if (nyVar2 != null) {
                                dc7 dc7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = nyVar2;
                                obj.b = new float[4];
                                dc7Var2.m0 = obj;
                                dc7Var2.n0 = nyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = li7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = li7.s1(chatActivityEnterView.R).y1(djc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            ca7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(rx6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            ca7 ca7Var = chatActivityEnterView.I3;
                            if (ca7Var != null && !ca7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                ca7 ca7Var2 = chatActivityEnterView.J3;
                                if (ca7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = ca7Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            ca7 ca7Var3 = new ca7(chatActivityEnterView.R, tL_message, false, false);
                            ca7 ca7Var4 = chatActivityEnterView.I3;
                            if (ca7Var4 != null && !ca7Var4.p) {
                                ca7Var3.C = ca7Var4;
                            }
                            ca7Var3.B0 = true;
                            ca7Var3.W2 = Boolean.TRUE;
                            ca7Var3.D = 0;
                            ca7Var3.n0(null);
                            ca7Var3.w1 = true;
                            chatActivityEnterView.M0.r(ah4.t(ca7Var3));
                            ix1 ix1Var = new ix1(chatActivityEnterView, zArr, vvcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(jy1Var, true, new u81(ix1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(hw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.n7);
                            }
                            uz5 I = uz5.I(chatActivityEnterView, ewbVar, jy1Var);
                            if (hw1Var == null || !rjc.D(hw1Var.i())) {
                                z = false;
                            }
                            if (hw1Var != null && hw1Var.N4()) {
                                if (z) {
                                    i = 2131745164;
                                } else {
                                    i = 2131745515;
                                }
                                I.b(2131232087, jh6.M0(i, null), new ek1(chatActivityEnterView, ix1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, jh6.M0(2131745233, null), new jp1(ix1Var, (byte) 13), false);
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
