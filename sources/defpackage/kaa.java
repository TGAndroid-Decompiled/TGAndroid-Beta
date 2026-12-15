package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class kaa implements jmc {
    public final byte a;
    public final naa b;

    public kaa(naa naaVar, byte b) {
        this.a = b;
        this.b = naaVar;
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
                kjc kjcVar = (kjc) obj2;
                naa naaVar = this.b;
                dj7 dj7Var = naaVar.V1;
                kjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(zhc.F(bm.M(64.0f)));
                if (naaVar.Q1 || naaVar.Y1) {
                    M += naaVar.T0(true, arrayList, fi6.M0(2131753891, null), naaVar.S1, false, false, -1);
                }
                if (!naaVar.Q1) {
                    if (TextUtils.isEmpty(naaVar.h2) && !naaVar.Y1) {
                        kjcVar.V();
                        zhc c = zhc.c(1, 2131232036, fi6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        kjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!naaVar.Y1 && dj7Var != null) {
                        M += naaVar.T0(true, arrayList, fi6.M0(2131753890, null), dj7Var.c, dj7Var.f, !dj7Var.e, 2);
                    }
                    String M0 = fi6.M0(2131753893, null);
                    ArrayList arrayList2 = naaVar.T1;
                    if (!naaVar.l2 && !naaVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + naaVar.T0(false, arrayList, M0, arrayList2, z, naaVar.j2, 3);
                    String M02 = fi6.M0(2131753892, null);
                    ArrayList arrayList3 = naaVar.U1;
                    if (!naaVar.s2 && !naaVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + naaVar.T0(false, arrayList, M02, arrayList3, z2, naaVar.q2, 4);
                }
                int size = arrayList.size();
                if (!naaVar.Q1 && TextUtils.isEmpty(naaVar.h2) && !naaVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(naaVar.h2)) {
                        arrayList.add(j32.i(fi6.M0(2131747890, null), fi6.M0(2131747889, null)));
                    } else {
                        String M03 = fi6.M0(2131747889, null);
                        if (naaVar.h2.length() >= 3) {
                            i2 = 2131747887;
                        } else {
                            i2 = 2131747888;
                        }
                        arrayList.add(j32.i(bm.V2(fi6.a0(null, null, i2, naaVar.h2)), M03));
                    }
                }
                arrayList.add(zhc.E(null));
                arrayList.add(zhc.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                naa naaVar2 = this.b;
                ArrayList arrayList4 = naaVar2.U1;
                naaVar2.r2 = false;
                naaVar2.s2 = false;
                if (messages_botresults != null) {
                    ij7.s1(naaVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = naaVar2.y2;
                                naaVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = wkc.h(naaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new xa7(naaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    naaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(naaVar2.p2)) {
                        z3 = true;
                    }
                    naaVar2.q2 = z3;
                    naaVar2.f2.O(true);
                    return;
                }
                naaVar2.f2.O(true);
                return;
        }
    }
}
