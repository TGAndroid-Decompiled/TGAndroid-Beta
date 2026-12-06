package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class s8a implements fkc {
    public final byte a;
    public final v8a b;

    public s8a(v8a v8aVar, byte b) {
        this.a = b;
        this.b = v8aVar;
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
                hhc hhcVar = (hhc) obj2;
                v8a v8aVar = this.b;
                lh7 lh7Var = v8aVar.V1;
                hhcVar.G = true;
                int M = ul.M(64.0f);
                arrayList.add(yfc.E(ul.M(64.0f)));
                if (v8aVar.Q1 || v8aVar.Y1) {
                    M += v8aVar.T0(true, arrayList, fg6.M0(2131753890, null), v8aVar.S1, false, false, -1);
                }
                if (!v8aVar.Q1) {
                    if (TextUtils.isEmpty(v8aVar.h2) && !v8aVar.Y1) {
                        hhcVar.V();
                        yfc c = yfc.c(1, 2131232034, fg6.M0(2131744205, null));
                        c.r = true;
                        arrayList.add(c);
                        hhcVar.U();
                        M += ul.M(50.0f);
                    }
                    if (!v8aVar.Y1 && lh7Var != null) {
                        M += v8aVar.T0(true, arrayList, fg6.M0(2131753889, null), lh7Var.c, lh7Var.f, !lh7Var.e, 2);
                    }
                    String M0 = fg6.M0(2131753892, null);
                    ArrayList arrayList2 = v8aVar.T1;
                    if (!v8aVar.l2 && !v8aVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + v8aVar.T0(false, arrayList, M0, arrayList2, z, v8aVar.j2, 3);
                    String M02 = fg6.M0(2131753891, null);
                    ArrayList arrayList3 = v8aVar.U1;
                    if (!v8aVar.s2 && !v8aVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + v8aVar.T0(false, arrayList, M02, arrayList3, z2, v8aVar.q2, 4);
                }
                int size = arrayList.size();
                if (!v8aVar.Q1 && TextUtils.isEmpty(v8aVar.h2) && !v8aVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(v8aVar.h2)) {
                        arrayList.add(j32.i(fg6.M0(2131747923, null), fg6.M0(2131747922, null)));
                    } else {
                        String M03 = fg6.M0(2131747922, null);
                        if (v8aVar.h2.length() >= 3) {
                            i2 = 2131747920;
                        } else {
                            i2 = 2131747921;
                        }
                        arrayList.add(j32.i(ul.U2(fg6.a0(null, null, i2, v8aVar.h2)), M03));
                    }
                }
                arrayList.add(yfc.D(null));
                arrayList.add(yfc.E(Math.max(0, ul.M(24.0f) + (((ul.q.y - (ul.M(12.0f) + M)) - ul.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                v8a v8aVar2 = this.b;
                ArrayList arrayList4 = v8aVar2.U1;
                v8aVar2.r2 = false;
                v8aVar2.s2 = false;
                if (messages_botresults != null) {
                    qh7.s1(v8aVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = v8aVar2.y2;
                                v8aVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = uic.h(v8aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new k97(v8aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    v8aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(v8aVar2.p2)) {
                        z3 = true;
                    }
                    v8aVar2.q2 = z3;
                    v8aVar2.f2.O(true);
                    return;
                }
                v8aVar2.f2.O(true);
                return;
        }
    }
}
