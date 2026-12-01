package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class nsc implements Runnable {
    public final byte a;
    public final rsc b;

    public nsc(rsc rscVar, byte b) {
        this.a = b;
        this.b = rscVar;
    }

    @Override
    public final void run() {
        rsc rscVar;
        px pxVar;
        int i;
        byte b = this.a;
        rsc rscVar2 = this.b;
        switch (b) {
            case 0:
                if (!rscVar2.R && rscVar2.W <= 0.0f && (rscVar = ((zsc) rscVar2.a.e).L) != null) {
                    gl.C2(rscVar);
                    return;
                }
                return;
            default:
                if (rscVar2.f0 == 0) {
                    rscVar2.f0 = -1;
                    rscVar2.invalidate();
                    try {
                        rscVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    zsc zscVar = (zsc) rscVar2.a.e;
                    String trim = zscVar.n.trim();
                    if (!trim.isEmpty() && zscVar.c == 4) {
                        c cVar = zscVar.b;
                        boolean z = true;
                        ssc sscVar = new ssc(zscVar, (byte) 1);
                        rsc rscVar3 = zscVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.X7;
                        ysb ysbVar = chatActivityEnterView.K4;
                        ov1 ov1Var = chatActivityEnterView.E3;
                        qx1 qx1Var = chatActivityEnterView.K0;
                        if (qx1Var != null && qx1Var.getWidth() > 0) {
                            aa7 aa7Var = chatActivityEnterView.M0;
                            if (aa7Var != null) {
                                aa7Var.f(false);
                            }
                            gl.r(chatActivityEnterView.p6);
                            ny1 ny1Var = new ny1(chatActivityEnterView, chatActivityEnterView.getContext(), ysbVar, rscVar3);
                            chatActivityEnterView.M0 = ny1Var;
                            ny1Var.setOnDismissListener(new pw1(chatActivityEnterView, (byte) 0));
                            if (rscVar3 != null) {
                                pxVar = new px(rscVar3);
                            } else {
                                pxVar = null;
                            }
                            boolean[] zArr = new boolean[1];
                            if (pxVar != null) {
                                aa7 aa7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = pxVar;
                                obj.b = new float[4];
                                aa7Var2.m0 = obj;
                                aa7Var2.n0 = pxVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = fg7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = fg7.s1(chatActivityEnterView.R).y1(bgc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            a87.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(ov6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            a87 a87Var = chatActivityEnterView.I3;
                            if (a87Var != null && !a87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                a87 a87Var2 = chatActivityEnterView.J3;
                                if (a87Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = a87Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            a87 a87Var3 = new a87(chatActivityEnterView.R, tL_message, false, false);
                            a87 a87Var4 = chatActivityEnterView.I3;
                            if (a87Var4 != null && !a87Var4.p) {
                                a87Var3.C = a87Var4;
                            }
                            a87Var3.B0 = true;
                            a87Var3.W2 = Boolean.TRUE;
                            a87Var3.D = 0;
                            a87Var3.n0(null);
                            a87Var3.w1 = true;
                            chatActivityEnterView.M0.r(of4.u(a87Var3));
                            qw1 qw1Var = new qw1(chatActivityEnterView, zArr, sscVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(qx1Var, true, new f91(qw1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(ov1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.o7);
                            }
                            ix5 I = ix5.I(chatActivityEnterView, ysbVar, qx1Var);
                            if (ov1Var == null || !ogc.D(ov1Var.i())) {
                                z = false;
                            }
                            if (ov1Var != null && ov1Var.L4()) {
                                if (z) {
                                    i = 2131745234;
                                } else {
                                    i = 2131745579;
                                }
                                I.b(2131232085, ve6.M0(i, null), new xj1(chatActivityEnterView, qw1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, ve6.M0(2131745303, null), new no1(qw1Var, (byte) 13), false);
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
