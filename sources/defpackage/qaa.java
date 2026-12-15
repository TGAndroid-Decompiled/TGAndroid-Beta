package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class qaa implements vmc {
    public final byte a;
    public final taa b;

    public qaa(taa taaVar, byte b) {
        this.a = b;
        this.b = taaVar;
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
                vjc vjcVar = (vjc) obj2;
                taa taaVar = this.b;
                jj7 jj7Var = taaVar.V1;
                vjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(kic.F(bm.M(64.0f)));
                if (taaVar.Q1 || taaVar.Y1) {
                    M += taaVar.T0(true, arrayList, ki6.M0(2131753891, null), taaVar.S1, false, false, -1);
                }
                if (!taaVar.Q1) {
                    if (TextUtils.isEmpty(taaVar.h2) && !taaVar.Y1) {
                        vjcVar.V();
                        kic c = kic.c(1, 2131232036, ki6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        vjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!taaVar.Y1 && jj7Var != null) {
                        M += taaVar.T0(true, arrayList, ki6.M0(2131753890, null), jj7Var.c, jj7Var.f, !jj7Var.e, 2);
                    }
                    String M0 = ki6.M0(2131753893, null);
                    ArrayList arrayList2 = taaVar.T1;
                    if (!taaVar.l2 && !taaVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + taaVar.T0(false, arrayList, M0, arrayList2, z, taaVar.j2, 3);
                    String M02 = ki6.M0(2131753892, null);
                    ArrayList arrayList3 = taaVar.U1;
                    if (!taaVar.s2 && !taaVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + taaVar.T0(false, arrayList, M02, arrayList3, z2, taaVar.q2, 4);
                }
                int size = arrayList.size();
                if (!taaVar.Q1 && TextUtils.isEmpty(taaVar.h2) && !taaVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(taaVar.h2)) {
                        arrayList.add(j32.i(ki6.M0(2131747890, null), ki6.M0(2131747889, null)));
                    } else {
                        String M03 = ki6.M0(2131747889, null);
                        if (taaVar.h2.length() >= 3) {
                            i2 = 2131747887;
                        } else {
                            i2 = 2131747888;
                        }
                        arrayList.add(j32.i(bm.V2(ki6.a0(null, null, i2, taaVar.h2)), M03));
                    }
                }
                arrayList.add(kic.E(null));
                arrayList.add(kic.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                taa taaVar2 = this.b;
                ArrayList arrayList4 = taaVar2.U1;
                taaVar2.r2 = false;
                taaVar2.s2 = false;
                if (messages_botresults != null) {
                    oj7.s1(taaVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = taaVar2.y2;
                                taaVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ilc.h(taaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new db7(taaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    taaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(taaVar2.p2)) {
                        z3 = true;
                    }
                    taaVar2.q2 = z3;
                    taaVar2.f2.O(true);
                    return;
                }
                taaVar2.f2.O(true);
                return;
        }
    }
}
