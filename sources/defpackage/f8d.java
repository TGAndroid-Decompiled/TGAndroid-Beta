package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class f8d implements Runnable {
    public final byte a;
    public final j8d b;

    public f8d(j8d j8dVar, byte b) {
        this.a = b;
        this.b = j8dVar;
    }

    @Override
    public final void run() {
        j8d j8dVar;
        ty tyVar;
        int i;
        byte b = this.a;
        j8d j8dVar2 = this.b;
        switch (b) {
            case 0:
                if (!j8dVar2.T && j8dVar2.b0 <= 0.0f && (j8dVar = ((s8d) j8dVar2.a.e).R) != null) {
                    cm.E2(j8dVar);
                    return;
                }
                return;
            default:
                if (j8dVar2.h0 == 8) {
                    j8dVar2.h0 = -1;
                    j8dVar2.invalidate();
                    try {
                        j8dVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    s8d s8dVar = (s8d) j8dVar2.a.e;
                    String trim = s8dVar.n.trim();
                    if (!trim.isEmpty() && s8dVar.c == 4) {
                        c cVar = s8dVar.b;
                        k8d k8dVar = new k8d(s8dVar, (byte) 4);
                        j8d j8dVar3 = s8dVar.R;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        float f = ChatActivityEnterView.j9;
                        f6c f6cVar = chatActivityEnterView.N4;
                        zw1 zw1Var = chatActivityEnterView.H3;
                        gz1 gz1Var = chatActivityEnterView.N0;
                        if (gz1Var != null && gz1Var.getWidth() > 0) {
                            ui7 ui7Var = chatActivityEnterView.P0;
                            if (ui7Var != null) {
                                ui7Var.f(false);
                            }
                            cm.r(chatActivityEnterView.r6);
                            d02 d02Var = new d02(chatActivityEnterView, chatActivityEnterView.getContext(), f6cVar, j8dVar3);
                            chatActivityEnterView.P0 = d02Var;
                            d02Var.setOnDismissListener(new dy1(chatActivityEnterView, (byte) 0));
                            if (j8dVar3 != null) {
                                tyVar = new ty(j8dVar3);
                            } else {
                                tyVar = null;
                            }
                            boolean z = true;
                            ty tyVar2 = tyVar;
                            boolean[] zArr = new boolean[1];
                            if (tyVar2 != null) {
                                ui7 ui7Var2 = chatActivityEnterView.P0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = tyVar2;
                                obj.b = new float[4];
                                ui7Var2.p0 = obj;
                                ui7Var2.q0 = tyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ep7.s1(chatActivityEnterView.U).y1(chatActivityEnterView.I3);
                            tL_message.from_id = ep7.s1(chatActivityEnterView.U).y1(ztc.h(chatActivityEnterView.U).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            ug7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(l47.d0(chatActivityEnterView.U).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            ug7 ug7Var = chatActivityEnterView.L3;
                            if (ug7Var != null && !ug7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                ug7 ug7Var2 = chatActivityEnterView.M3;
                                if (ug7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = ug7Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            ug7 ug7Var3 = new ug7(chatActivityEnterView.U, tL_message, false, false);
                            ug7 ug7Var4 = chatActivityEnterView.L3;
                            if (ug7Var4 != null && !ug7Var4.p) {
                                ug7Var3.C = ug7Var4;
                            }
                            ug7Var3.B0 = true;
                            ug7Var3.X2 = Boolean.TRUE;
                            ug7Var3.D = 0;
                            ug7Var3.n0(null);
                            ug7Var3.w1 = true;
                            chatActivityEnterView.P0.r(ny6.r(ug7Var3));
                            ey1 ey1Var = new ey1(chatActivityEnterView, zArr, k8dVar, trim, (byte) 0);
                            chatActivityEnterView.P0.s(gz1Var, true, new o91(ey1Var, (byte) 11));
                            if (chatActivityEnterView.I3 >= 0) {
                                chatActivityEnterView.P0.a(zw1Var);
                                chatActivityEnterView.P0.p(chatActivityEnterView.y8);
                            }
                            y56 I = y56.I(chatActivityEnterView, f6cVar, gz1Var);
                            if (zw1Var == null || !muc.D(zw1Var.j())) {
                                z = false;
                            }
                            if (zw1Var != null && zw1Var.S4()) {
                                if (z) {
                                    i = 2131745112;
                                } else {
                                    i = 2131745463;
                                }
                                I.b(2131232091, on6.M0(i, null), new bl1(chatActivityEnterView, ey1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.d())) {
                                I.b(2131231517, on6.M0(2131745181, null), new fq1(ey1Var, (byte) 12), false);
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
