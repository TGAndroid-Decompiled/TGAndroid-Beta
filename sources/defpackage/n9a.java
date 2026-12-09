package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class n9a implements zkc {
    public final byte a;
    public final q9a b;

    public n9a(q9a q9aVar, byte b) {
        this.a = b;
        this.b = q9aVar;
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
                bic bicVar = (bic) obj2;
                q9a q9aVar = this.b;
                si7 si7Var = q9aVar.V1;
                bicVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(sgc.E(bm.M(64.0f)));
                if (q9aVar.Q1 || q9aVar.Y1) {
                    M += q9aVar.T0(true, arrayList, kh6.M0(2131753890, null), q9aVar.S1, false, false, -1);
                }
                if (!q9aVar.Q1) {
                    if (TextUtils.isEmpty(q9aVar.h2) && !q9aVar.Y1) {
                        bicVar.V();
                        sgc c = sgc.c(1, 2131232036, kh6.M0(2131744196, null));
                        c.r = true;
                        arrayList.add(c);
                        bicVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!q9aVar.Y1 && si7Var != null) {
                        M += q9aVar.T0(true, arrayList, kh6.M0(2131753889, null), si7Var.c, si7Var.f, !si7Var.e, 2);
                    }
                    String M0 = kh6.M0(2131753892, null);
                    ArrayList arrayList2 = q9aVar.T1;
                    if (!q9aVar.l2 && !q9aVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + q9aVar.T0(false, arrayList, M0, arrayList2, z, q9aVar.j2, 3);
                    String M02 = kh6.M0(2131753891, null);
                    ArrayList arrayList3 = q9aVar.U1;
                    if (!q9aVar.s2 && !q9aVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + q9aVar.T0(false, arrayList, M02, arrayList3, z2, q9aVar.q2, 4);
                }
                int size = arrayList.size();
                if (!q9aVar.Q1 && TextUtils.isEmpty(q9aVar.h2) && !q9aVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(q9aVar.h2)) {
                        arrayList.add(n32.i(kh6.M0(2131747914, null), kh6.M0(2131747913, null)));
                    } else {
                        String M03 = kh6.M0(2131747913, null);
                        if (q9aVar.h2.length() >= 3) {
                            i2 = 2131747911;
                        } else {
                            i2 = 2131747912;
                        }
                        arrayList.add(n32.i(bm.V2(kh6.a0(null, null, i2, q9aVar.h2)), M03));
                    }
                }
                arrayList.add(sgc.D(null));
                arrayList.add(sgc.E(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                q9a q9aVar2 = this.b;
                ArrayList arrayList4 = q9aVar2.U1;
                q9aVar2.r2 = false;
                q9aVar2.s2 = false;
                if (messages_botresults != null) {
                    xi7.s1(q9aVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = q9aVar2.y2;
                                q9aVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = njc.h(q9aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new pa7(q9aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    q9aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(q9aVar2.p2)) {
                        z3 = true;
                    }
                    q9aVar2.q2 = z3;
                    q9aVar2.f2.O(true);
                    return;
                }
                q9aVar2.f2.O(true);
                return;
        }
    }
}
