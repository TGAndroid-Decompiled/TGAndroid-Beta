package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class gvc implements Runnable {
    public final byte a;
    public final kvc b;

    public gvc(kvc kvcVar, byte b) {
        this.a = b;
        this.b = kvcVar;
    }

    @Override
    public final void run() {
        kvc kvcVar;
        jy jyVar;
        int i;
        byte b = this.a;
        kvc kvcVar2 = this.b;
        switch (b) {
            case 0:
                if (!kvcVar2.R && kvcVar2.W <= 0.0f && (kvcVar = ((svc) kvcVar2.a.e).L) != null) {
                    ul.D2(kvcVar);
                    return;
                }
                return;
            default:
                if (kvcVar2.f0 == 0) {
                    kvcVar2.f0 = -1;
                    kvcVar2.invalidate();
                    try {
                        kvcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    svc svcVar = (svc) kvcVar2.a.e;
                    String trim = svcVar.n.trim();
                    if (!trim.isEmpty() && svcVar.c == 4) {
                        c cVar = svcVar.b;
                        lvc lvcVar = new lvc(svcVar, (byte) 3);
                        kvc kvcVar3 = svcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.W7;
                        nvb nvbVar = chatActivityEnterView.K4;
                        gw1 gw1Var = chatActivityEnterView.E3;
                        iy1 iy1Var = chatActivityEnterView.K0;
                        if (iy1Var != null && iy1Var.getWidth() > 0) {
                            kb7 kb7Var = chatActivityEnterView.M0;
                            if (kb7Var != null) {
                                kb7Var.f(false);
                            }
                            ul.r(chatActivityEnterView.o6);
                            fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), nvbVar, kvcVar3);
                            chatActivityEnterView.M0 = fz1Var;
                            fz1Var.setOnDismissListener(new hx1(chatActivityEnterView, (byte) 0));
                            if (kvcVar3 != null) {
                                jyVar = new jy(kvcVar3);
                            } else {
                                jyVar = null;
                            }
                            boolean z = true;
                            jy jyVar2 = jyVar;
                            boolean[] zArr = new boolean[1];
                            if (jyVar2 != null) {
                                kb7 kb7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = jyVar2;
                                obj.b = new float[4];
                                kb7Var2.m0 = obj;
                                kb7Var2.n0 = jyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = qh7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = qh7.s1(chatActivityEnterView.R).y1(uic.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            k97.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(yw6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            k97 k97Var = chatActivityEnterView.I3;
                            if (k97Var != null && !k97Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                k97 k97Var2 = chatActivityEnterView.J3;
                                if (k97Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = k97Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            k97 k97Var3 = new k97(chatActivityEnterView.R, tL_message, false, false);
                            k97 k97Var4 = chatActivityEnterView.I3;
                            if (k97Var4 != null && !k97Var4.p) {
                                k97Var3.C = k97Var4;
                            }
                            k97Var3.B0 = true;
                            k97Var3.W2 = Boolean.TRUE;
                            k97Var3.D = 0;
                            k97Var3.n0(null);
                            k97Var3.w1 = true;
                            chatActivityEnterView.M0.r(xg4.t(k97Var3));
                            ix1 ix1Var = new ix1(chatActivityEnterView, zArr, lvcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(iy1Var, true, new x91(ix1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(gw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.n7);
                            }
                            sy5 I = sy5.I(chatActivityEnterView, nvbVar, iy1Var);
                            if (gw1Var == null || !ijc.D(gw1Var.i())) {
                                z = false;
                            }
                            if (gw1Var != null && gw1Var.M4()) {
                                if (z) {
                                    i = 2131745187;
                                } else {
                                    i = 2131745532;
                                }
                                I.b(2131232085, fg6.M0(i, null), new qk1(chatActivityEnterView, ix1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, fg6.M0(2131745256, null), new hp1(ix1Var, (byte) 13), false);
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
