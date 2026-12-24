package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class d1d implements Runnable {
    public final byte a;
    public final h1d b;

    public d1d(h1d h1dVar, byte b) {
        this.a = b;
        this.b = h1dVar;
    }

    @Override
    public final void run() {
        h1d h1dVar;
        oy oyVar;
        int i;
        byte b = this.a;
        h1d h1dVar2 = this.b;
        switch (b) {
            case 0:
                if (!h1dVar2.Q && h1dVar2.V <= 0.0f && (h1dVar = ((q1d) h1dVar2.a.e).O) != null) {
                    bm.F2(h1dVar);
                    return;
                }
                return;
            default:
                if (h1dVar2.e0 == 8) {
                    h1dVar2.e0 = -1;
                    h1dVar2.invalidate();
                    try {
                        h1dVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    q1d q1dVar = (q1d) h1dVar2.a.e;
                    String trim = q1dVar.n.trim();
                    if (!trim.isEmpty() && q1dVar.c == 4) {
                        c cVar = q1dVar.b;
                        i1d i1dVar = new i1d(q1dVar, (byte) 4);
                        h1d h1dVar3 = q1dVar.O;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.V7;
                        k0c k0cVar = chatActivityEnterView.K4;
                        zv1 zv1Var = chatActivityEnterView.E3;
                        cy1 cy1Var = chatActivityEnterView.K0;
                        if (cy1Var != null && cy1Var.getWidth() > 0) {
                            fe7 fe7Var = chatActivityEnterView.M0;
                            if (fe7Var != null) {
                                fe7Var.f(false);
                            }
                            bm.r(chatActivityEnterView.o6);
                            yy1 yy1Var = new yy1(chatActivityEnterView, chatActivityEnterView.getContext(), k0cVar, h1dVar3);
                            chatActivityEnterView.M0 = yy1Var;
                            yy1Var.setOnDismissListener(new bx1(chatActivityEnterView, (byte) 0));
                            if (h1dVar3 != null) {
                                oyVar = new oy(h1dVar3);
                            } else {
                                oyVar = null;
                            }
                            boolean z = true;
                            oy oyVar2 = oyVar;
                            boolean[] zArr = new boolean[1];
                            if (oyVar2 != null) {
                                fe7 fe7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = oyVar2;
                                obj.b = new float[4];
                                fe7Var2.m0 = obj;
                                fe7Var2.n0 = oyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = pk7.u1(chatActivityEnterView.R).A1(chatActivityEnterView.F3);
                            tL_message.from_id = pk7.u1(chatActivityEnterView.R).A1(znc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            fc7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(uz6.e0(chatActivityEnterView.R).Z(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            fc7 fc7Var = chatActivityEnterView.I3;
                            if (fc7Var != null && !fc7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                fc7 fc7Var2 = chatActivityEnterView.J3;
                                if (fc7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = fc7Var2.i1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            fc7 fc7Var3 = new fc7(chatActivityEnterView.R, tL_message, false, false);
                            fc7 fc7Var4 = chatActivityEnterView.I3;
                            if (fc7Var4 != null && !fc7Var4.p) {
                                fc7Var3.C = fc7Var4;
                            }
                            fc7Var3.B0 = true;
                            fc7Var3.d3 = Boolean.TRUE;
                            fc7Var3.D = 0;
                            fc7Var3.o0(null);
                            fc7Var3.w1 = true;
                            chatActivityEnterView.M0.r(ho4.t(fc7Var3));
                            cx1 cx1Var = new cx1(chatActivityEnterView, zArr, i1dVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(cy1Var, true, new u81(cx1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(zv1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.l7);
                            }
                            g16 I = g16.I(chatActivityEnterView, k0cVar, cy1Var);
                            if (zv1Var == null || !moc.D(zv1Var.i())) {
                                z = false;
                            }
                            if (zv1Var != null && zv1Var.L4()) {
                                if (z) {
                                    i = 2131745098;
                                } else {
                                    i = 2131745449;
                                }
                                I.b(2131232091, wi6.M0(i, null), new ek1(chatActivityEnterView, cx1Var, (byte) 25), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231517, wi6.M0(2131745167, null), new ep1(cx1Var, (byte) 13), false);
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
