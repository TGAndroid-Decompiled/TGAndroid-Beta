package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class f9d implements Runnable {
    public final byte a;
    public final j9d b;

    public f9d(j9d j9dVar, byte b) {
        this.a = b;
        this.b = j9dVar;
    }

    @Override
    public final void run() {
        j9d j9dVar;
        tz tzVar;
        int i;
        byte b = this.a;
        j9d j9dVar2 = this.b;
        switch (b) {
            case 0:
                if (!j9dVar2.T && j9dVar2.b0 <= 0.0f && (j9dVar = ((u9d) j9dVar2.a.e).R) != null) {
                    cn.F2(j9dVar);
                    return;
                }
                return;
            default:
                if (j9dVar2.h0 == 8) {
                    j9dVar2.h0 = -1;
                    j9dVar2.invalidate();
                    try {
                        j9dVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    u9d u9dVar = (u9d) j9dVar2.a.e;
                    String trim = u9dVar.n.trim();
                    if (!trim.isEmpty() && u9dVar.c == 4) {
                        c cVar = u9dVar.b;
                        k9d k9dVar = new k9d(u9dVar, (byte) 4);
                        j9d j9dVar3 = u9dVar.R;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        float f = ChatActivityEnterView.s9;
                        z6c z6cVar = chatActivityEnterView.N4;
                        wx1 wx1Var = chatActivityEnterView.H3;
                        c02 c02Var = chatActivityEnterView.N0;
                        if (c02Var != null && c02Var.getWidth() > 0) {
                            qj7 qj7Var = chatActivityEnterView.P0;
                            if (qj7Var != null) {
                                qj7Var.f(false);
                            }
                            cn.r(chatActivityEnterView.r6);
                            z02 z02Var = new z02(chatActivityEnterView, chatActivityEnterView.getContext(), z6cVar, j9dVar3);
                            chatActivityEnterView.P0 = z02Var;
                            z02Var.setOnDismissListener(new cz1(chatActivityEnterView, (byte) 0));
                            if (j9dVar3 != null) {
                                tzVar = new tz(j9dVar3);
                            } else {
                                tzVar = null;
                            }
                            boolean z = true;
                            tz tzVar2 = tzVar;
                            boolean[] zArr = new boolean[1];
                            if (tzVar2 != null) {
                                qj7 qj7Var2 = chatActivityEnterView.P0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = tzVar2;
                                obj.b = new float[4];
                                qj7Var2.p0 = obj;
                                qj7Var2.q0 = tzVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = cq7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                            tL_message.from_id = cq7.w1(chatActivityEnterView.U).C1(yuc.h(chatActivityEnterView.U).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            qh7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(i57.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            qh7 qh7Var = chatActivityEnterView.L3;
                            if (qh7Var != null && !qh7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                qh7 qh7Var2 = chatActivityEnterView.M3;
                                if (qh7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = qh7Var2.i1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            qh7 qh7Var3 = new qh7(chatActivityEnterView.U, tL_message, false, false);
                            qh7 qh7Var4 = chatActivityEnterView.L3;
                            if (qh7Var4 != null && !qh7Var4.p) {
                                qh7Var3.C = qh7Var4;
                            }
                            qh7Var3.B0 = true;
                            qh7Var3.c3 = Boolean.TRUE;
                            qh7Var3.D = 0;
                            qh7Var3.o0(null);
                            qh7Var3.w1 = true;
                            chatActivityEnterView.P0.r(jz6.s(qh7Var3));
                            dz1 dz1Var = new dz1(chatActivityEnterView, zArr, k9dVar, trim, (byte) 0);
                            chatActivityEnterView.P0.s(c02Var, true, new x91(dz1Var, (byte) 12));
                            if (chatActivityEnterView.I3 >= 0) {
                                chatActivityEnterView.P0.a(wx1Var);
                                chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                            }
                            d76 I = d76.I(chatActivityEnterView, z6cVar, c02Var);
                            if (wx1Var == null || !lvc.D(wx1Var.j())) {
                                z = false;
                            }
                            if (wx1Var != null && wx1Var.S4()) {
                                if (z) {
                                    i = 2131745070;
                                } else {
                                    i = 2131745421;
                                }
                                I.b(2131232092, uo6.M0(i, null), new bl1(chatActivityEnterView, dz1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.d())) {
                                I.b(2131231518, uo6.M0(2131745139, null), new xq1(dz1Var, (byte) 14), false);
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
