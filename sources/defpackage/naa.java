package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class naa implements qmc {
    public final byte a;
    public final qaa b;

    public naa(qaa qaaVar, byte b) {
        this.a = b;
        this.b = qaaVar;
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
                rjc rjcVar = (rjc) obj2;
                qaa qaaVar = this.b;
                gj7 gj7Var = qaaVar.V1;
                rjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(gic.F(bm.M(64.0f)));
                if (qaaVar.Q1 || qaaVar.Y1) {
                    M += qaaVar.T0(true, arrayList, hi6.M0(2131753891, null), qaaVar.S1, false, false, -1);
                }
                if (!qaaVar.Q1) {
                    if (TextUtils.isEmpty(qaaVar.h2) && !qaaVar.Y1) {
                        rjcVar.V();
                        gic c = gic.c(1, 2131232036, hi6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        rjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!qaaVar.Y1 && gj7Var != null) {
                        M += qaaVar.T0(true, arrayList, hi6.M0(2131753890, null), gj7Var.c, gj7Var.f, !gj7Var.e, 2);
                    }
                    String M0 = hi6.M0(2131753893, null);
                    ArrayList arrayList2 = qaaVar.T1;
                    if (!qaaVar.l2 && !qaaVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + qaaVar.T0(false, arrayList, M0, arrayList2, z, qaaVar.j2, 3);
                    String M02 = hi6.M0(2131753892, null);
                    ArrayList arrayList3 = qaaVar.U1;
                    if (!qaaVar.s2 && !qaaVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + qaaVar.T0(false, arrayList, M02, arrayList3, z2, qaaVar.q2, 4);
                }
                int size = arrayList.size();
                if (!qaaVar.Q1 && TextUtils.isEmpty(qaaVar.h2) && !qaaVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(qaaVar.h2)) {
                        arrayList.add(j32.i(hi6.M0(2131747890, null), hi6.M0(2131747889, null)));
                    } else {
                        String M03 = hi6.M0(2131747889, null);
                        if (qaaVar.h2.length() >= 3) {
                            i2 = 2131747887;
                        } else {
                            i2 = 2131747888;
                        }
                        arrayList.add(j32.i(bm.V2(hi6.a0(null, null, i2, qaaVar.h2)), M03));
                    }
                }
                arrayList.add(gic.E(null));
                arrayList.add(gic.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qaa qaaVar2 = this.b;
                ArrayList arrayList4 = qaaVar2.U1;
                qaaVar2.r2 = false;
                qaaVar2.s2 = false;
                if (messages_botresults != null) {
                    lj7.s1(qaaVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = qaaVar2.y2;
                                qaaVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = dlc.h(qaaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new ab7(qaaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    qaaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(qaaVar2.p2)) {
                        z3 = true;
                    }
                    qaaVar2.q2 = z3;
                    qaaVar2.f2.O(true);
                    return;
                }
                qaaVar2.f2.O(true);
                return;
        }
    }
}
