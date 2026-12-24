package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class rad implements Runnable {
    public final byte a;
    public final vad b;

    public rad(vad vadVar, byte b) {
        this.a = b;
        this.b = vadVar;
    }

    @Override
    public final void run() {
        vad vadVar;
        tz tzVar;
        int i;
        byte b = this.a;
        vad vadVar2 = this.b;
        switch (b) {
            case 0:
                if (!vadVar2.T && vadVar2.b0 <= 0.0f && (vadVar = ((ebd) vadVar2.a.e).R) != null) {
                    cn.F2(vadVar);
                    return;
                }
                return;
            default:
                if (vadVar2.h0 == 8) {
                    vadVar2.h0 = -1;
                    vadVar2.invalidate();
                    try {
                        vadVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ebd ebdVar = (ebd) vadVar2.a.e;
                    String trim = ebdVar.n.trim();
                    if (!trim.isEmpty() && ebdVar.c == 4) {
                        c cVar = ebdVar.b;
                        wad wadVar = new wad(ebdVar, (byte) 4);
                        vad vadVar3 = ebdVar.R;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        float f = ChatActivityEnterView.s9;
                        h8c h8cVar = chatActivityEnterView.N4;
                        yx1 yx1Var = chatActivityEnterView.H3;
                        e02 e02Var = chatActivityEnterView.N0;
                        if (e02Var != null && e02Var.getWidth() > 0) {
                            fk7 fk7Var = chatActivityEnterView.P0;
                            if (fk7Var != null) {
                                fk7Var.f(false);
                            }
                            cn.r(chatActivityEnterView.r6);
                            b12 b12Var = new b12(chatActivityEnterView, chatActivityEnterView.getContext(), h8cVar, vadVar3);
                            chatActivityEnterView.P0 = b12Var;
                            b12Var.setOnDismissListener(new ez1(chatActivityEnterView, (byte) 0));
                            if (vadVar3 != null) {
                                tzVar = new tz(vadVar3);
                            } else {
                                tzVar = null;
                            }
                            boolean z = true;
                            tz tzVar2 = tzVar;
                            boolean[] zArr = new boolean[1];
                            if (tzVar2 != null) {
                                fk7 fk7Var2 = chatActivityEnterView.P0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = tzVar2;
                                obj.b = new float[4];
                                fk7Var2.p0 = obj;
                                fk7Var2.q0 = tzVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = pq7.v1(chatActivityEnterView.U).B1(chatActivityEnterView.I3);
                            tL_message.from_id = pq7.v1(chatActivityEnterView.U).B1(hwc.h(chatActivityEnterView.U).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            fi7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(x57.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            fi7 fi7Var = chatActivityEnterView.L3;
                            if (fi7Var != null && !fi7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                fi7 fi7Var2 = chatActivityEnterView.M3;
                                if (fi7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = fi7Var2.i1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            fi7 fi7Var3 = new fi7(chatActivityEnterView.U, tL_message, false, false);
                            fi7 fi7Var4 = chatActivityEnterView.L3;
                            if (fi7Var4 != null && !fi7Var4.p) {
                                fi7Var3.C = fi7Var4;
                            }
                            fi7Var3.B0 = true;
                            fi7Var3.c3 = Boolean.TRUE;
                            fi7Var3.D = 0;
                            fi7Var3.o0(null);
                            fi7Var3.w1 = true;
                            chatActivityEnterView.P0.r(yz6.r(fi7Var3));
                            fz1 fz1Var = new fz1(chatActivityEnterView, zArr, wadVar, trim, (byte) 0);
                            chatActivityEnterView.P0.s(e02Var, true, new z91(fz1Var, (byte) 12));
                            if (chatActivityEnterView.I3 >= 0) {
                                chatActivityEnterView.P0.a(yx1Var);
                                chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                            }
                            g76 I = g76.I(chatActivityEnterView, h8cVar, e02Var);
                            if (yx1Var == null || !uwc.D(yx1Var.j())) {
                                z = false;
                            }
                            if (yx1Var != null && yx1Var.S4()) {
                                if (z) {
                                    i = 2131745067;
                                } else {
                                    i = 2131745418;
                                }
                                I.b(2131232092, xo6.M0(i, null), new dl1(chatActivityEnterView, fz1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.d())) {
                                I.b(2131231518, xo6.M0(2131745136, null), new zq1(fz1Var, (byte) 14), false);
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
