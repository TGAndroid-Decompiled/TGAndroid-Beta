package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class qja implements jhe {
    public final byte a;
    public final vja b;

    public qja(vja vjaVar, byte b) {
        this.a = b;
        this.b = vjaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                vja vjaVar = this.b;
                fq7 fq7Var = vjaVar.Y1;
                wdeVar.J = true;
                int M = an.M(64.0f);
                arrayList.add(lce.F(an.M(64.0f)));
                if (vjaVar.T1 || vjaVar.b2) {
                    M += vjaVar.U0(true, arrayList, qo6.M0(2131753859, null), vjaVar.V1, false, false, -1);
                }
                if (!vjaVar.T1) {
                    if (TextUtils.isEmpty(vjaVar.k2) && !vjaVar.b2) {
                        wdeVar.V();
                        lce c = lce.c(1, 2131232041, qo6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        wdeVar.U();
                        M += an.M(50.0f);
                    }
                    if (!vjaVar.b2 && fq7Var != null) {
                        M += vjaVar.U0(true, arrayList, qo6.M0(2131753858, null), fq7Var.c, fq7Var.f, !fq7Var.e, 2);
                    }
                    String M0 = qo6.M0(2131753861, null);
                    ArrayList arrayList2 = vjaVar.W1;
                    if (!vjaVar.o2 && !vjaVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + vjaVar.U0(false, arrayList, M0, arrayList2, z, vjaVar.m2, 3);
                    String M02 = qo6.M0(2131753860, null);
                    ArrayList arrayList3 = vjaVar.X1;
                    if (!vjaVar.v2 && !vjaVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + vjaVar.U0(false, arrayList, M02, arrayList3, z2, vjaVar.t2, 4);
                }
                int size = arrayList.size();
                if (!vjaVar.T1 && TextUtils.isEmpty(vjaVar.k2) && !vjaVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(vjaVar.k2)) {
                        arrayList.add(b52.i(qo6.M0(2131747813, null), qo6.M0(2131747812, null)));
                    } else {
                        String M03 = qo6.M0(2131747812, null);
                        if (vjaVar.k2.length() >= 3) {
                            i2 = 2131747810;
                        } else {
                            i2 = 2131747811;
                        }
                        arrayList.add(b52.i(an.X2(qo6.a0(null, null, i2, vjaVar.k2)), M03));
                    }
                }
                arrayList.add(lce.E(null));
                arrayList.add(lce.F(Math.max(0, an.M(24.0f) + (((an.q.y - (an.M(12.0f) + M)) - an.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                vja vjaVar2 = this.b;
                ArrayList arrayList4 = vjaVar2.X1;
                vjaVar2.u2 = false;
                vjaVar2.v2 = false;
                if (messages_botresults != null) {
                    kq7.w1(vjaVar2.a).q4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList5 = messages_botresults.results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.BotInlineResult botInlineResult = arrayList5.get(i3);
                        i3++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i4 = vjaVar2.B2;
                                vjaVar2.B2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = mfe.h(vjaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new vh7(vjaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    vjaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(vjaVar2.s2)) {
                        z3 = true;
                    }
                    vjaVar2.t2 = z3;
                    vjaVar2.i2.O(true);
                    return;
                }
                vjaVar2.i2.O(true);
                return;
        }
    }
}
