package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class uxc implements Runnable {
    public final byte a;
    public final yxc b;

    public uxc(yxc yxcVar, byte b) {
        this.a = b;
        this.b = yxcVar;
    }

    @Override
    public final void run() {
        yxc yxcVar;
        oy oyVar;
        int i;
        byte b = this.a;
        yxc yxcVar2 = this.b;
        switch (b) {
            case 0:
                if (!yxcVar2.Q && yxcVar2.V <= 0.0f && (yxcVar = ((hyc) yxcVar2.a.e).O) != null) {
                    bm.E2(yxcVar);
                    return;
                }
                return;
            default:
                if (yxcVar2.e0 == 8) {
                    yxcVar2.e0 = -1;
                    yxcVar2.invalidate();
                    try {
                        yxcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    hyc hycVar = (hyc) yxcVar2.a.e;
                    String trim = hycVar.n.trim();
                    if (!trim.isEmpty() && hycVar.c == 4) {
                        c cVar = hycVar.b;
                        zxc zxcVar = new zxc(hycVar, (byte) 4);
                        yxc yxcVar3 = hycVar.O;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.U7;
                        ayb aybVar = chatActivityEnterView.K4;
                        gw1 gw1Var = chatActivityEnterView.E3;
                        jy1 jy1Var = chatActivityEnterView.K0;
                        if (jy1Var != null && jy1Var.getWidth() > 0) {
                            cd7 cd7Var = chatActivityEnterView.M0;
                            if (cd7Var != null) {
                                cd7Var.f(false);
                            }
                            bm.r(chatActivityEnterView.o6);
                            fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), aybVar, yxcVar3);
                            chatActivityEnterView.M0 = fz1Var;
                            fz1Var.setOnDismissListener(new ix1(chatActivityEnterView, (byte) 0));
                            if (yxcVar3 != null) {
                                oyVar = new oy(yxcVar3);
                            } else {
                                oyVar = null;
                            }
                            boolean z = true;
                            oy oyVar2 = oyVar;
                            boolean[] zArr = new boolean[1];
                            if (oyVar2 != null) {
                                cd7 cd7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = oyVar2;
                                obj.b = new float[4];
                                cd7Var2.m0 = obj;
                                cd7Var2.n0 = oyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = mj7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = mj7.s1(chatActivityEnterView.R).y1(glc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            bb7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(qy6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            bb7 bb7Var = chatActivityEnterView.I3;
                            if (bb7Var != null && !bb7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                bb7 bb7Var2 = chatActivityEnterView.J3;
                                if (bb7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = bb7Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            bb7 bb7Var3 = new bb7(chatActivityEnterView.R, tL_message, false, false);
                            bb7 bb7Var4 = chatActivityEnterView.I3;
                            if (bb7Var4 != null && !bb7Var4.p) {
                                bb7Var3.C = bb7Var4;
                            }
                            bb7Var3.B0 = true;
                            bb7Var3.X2 = Boolean.TRUE;
                            bb7Var3.D = 0;
                            bb7Var3.n0(null);
                            bb7Var3.w1 = true;
                            chatActivityEnterView.M0.r(jo4.t(bb7Var3));
                            jx1 jx1Var = new jx1(chatActivityEnterView, zArr, zxcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(jy1Var, true, new x81(jx1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(gw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.l7);
                            }
                            t06 I = t06.I(chatActivityEnterView, aybVar, jy1Var);
                            if (gw1Var == null || !tlc.D(gw1Var.h())) {
                                z = false;
                            }
                            if (gw1Var != null && gw1Var.L4()) {
                                if (z) {
                                    i = 2131745148;
                                } else {
                                    i = 2131745499;
                                }
                                I.b(2131232087, ii6.M0(i, null), new hk1(chatActivityEnterView, jx1Var, (byte) 25), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, ii6.M0(2131745217, null), new hp1(jx1Var, (byte) 13), false);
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
