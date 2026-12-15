package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class jxc implements Runnable {
    public final byte a;
    public final nxc b;

    public jxc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override
    public final void run() {
        nxc nxcVar;
        oy oyVar;
        int i;
        byte b = this.a;
        nxc nxcVar2 = this.b;
        switch (b) {
            case 0:
                if (!nxcVar2.Q && nxcVar2.V <= 0.0f && (nxcVar = ((wxc) nxcVar2.a.e).L) != null) {
                    bm.E2(nxcVar);
                    return;
                }
                return;
            default:
                if (nxcVar2.e0 == 8) {
                    nxcVar2.e0 = -1;
                    nxcVar2.invalidate();
                    try {
                        nxcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    wxc wxcVar = (wxc) nxcVar2.a.e;
                    String trim = wxcVar.n.trim();
                    if (!trim.isEmpty() && wxcVar.c == 4) {
                        c cVar = wxcVar.b;
                        oxc oxcVar = new oxc(wxcVar, (byte) 3);
                        nxc nxcVar3 = wxcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.U7;
                        rxb rxbVar = chatActivityEnterView.K4;
                        gw1 gw1Var = chatActivityEnterView.E3;
                        jy1 jy1Var = chatActivityEnterView.K0;
                        if (jy1Var != null && jy1Var.getWidth() > 0) {
                            yc7 yc7Var = chatActivityEnterView.M0;
                            if (yc7Var != null) {
                                yc7Var.f(false);
                            }
                            bm.r(chatActivityEnterView.o6);
                            fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), rxbVar, nxcVar3);
                            chatActivityEnterView.M0 = fz1Var;
                            fz1Var.setOnDismissListener(new hx1(chatActivityEnterView, (byte) 0));
                            if (nxcVar3 != null) {
                                oyVar = new oy(nxcVar3);
                            } else {
                                oyVar = null;
                            }
                            boolean z = true;
                            oy oyVar2 = oyVar;
                            boolean[] zArr = new boolean[1];
                            if (oyVar2 != null) {
                                yc7 yc7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = oyVar2;
                                obj.b = new float[4];
                                yc7Var2.m0 = obj;
                                yc7Var2.n0 = oyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ij7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = ij7.s1(chatActivityEnterView.R).y1(wkc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            xa7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(my6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            xa7 xa7Var = chatActivityEnterView.I3;
                            if (xa7Var != null && !xa7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                xa7 xa7Var2 = chatActivityEnterView.J3;
                                if (xa7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = xa7Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            xa7 xa7Var3 = new xa7(chatActivityEnterView.R, tL_message, false, false);
                            xa7 xa7Var4 = chatActivityEnterView.I3;
                            if (xa7Var4 != null && !xa7Var4.p) {
                                xa7Var3.C = xa7Var4;
                            }
                            xa7Var3.B0 = true;
                            xa7Var3.X2 = Boolean.TRUE;
                            xa7Var3.D = 0;
                            xa7Var3.n0(null);
                            xa7Var3.w1 = true;
                            chatActivityEnterView.M0.r(go4.t(xa7Var3));
                            ix1 ix1Var = new ix1(chatActivityEnterView, zArr, oxcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(jy1Var, true, new x81(ix1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(gw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.l7);
                            }
                            q06 I = q06.I(chatActivityEnterView, rxbVar, jy1Var);
                            if (gw1Var == null || !klc.D(gw1Var.h())) {
                                z = false;
                            }
                            if (gw1Var != null && gw1Var.L4()) {
                                if (z) {
                                    i = 2131745148;
                                } else {
                                    i = 2131745499;
                                }
                                I.b(2131232087, fi6.M0(i, null), new hk1(chatActivityEnterView, ix1Var, (byte) 25), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, fi6.M0(2131745217, null), new hp1(ix1Var, (byte) 13), false);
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
