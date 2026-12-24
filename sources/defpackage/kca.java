package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class kca implements vpc {
    public final byte a;
    public final oca b;

    public kca(oca ocaVar, byte b) {
        this.a = b;
        this.b = ocaVar;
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
                jmc jmcVar = (jmc) obj2;
                oca ocaVar = this.b;
                kk7 kk7Var = ocaVar.V1;
                jmcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(ykc.F(bm.M(64.0f)));
                if (ocaVar.Q1 || ocaVar.Y1) {
                    M += ocaVar.U0(true, arrayList, wi6.M0(2131753891, null), ocaVar.S1, false, false, -1);
                }
                if (!ocaVar.Q1) {
                    if (TextUtils.isEmpty(ocaVar.h2) && !ocaVar.Y1) {
                        jmcVar.V();
                        ykc c = ykc.c(1, 2131232040, wi6.M0(2131744087, null));
                        c.r = true;
                        arrayList.add(c);
                        jmcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!ocaVar.Y1 && kk7Var != null) {
                        M += ocaVar.U0(true, arrayList, wi6.M0(2131753890, null), kk7Var.c, kk7Var.f, !kk7Var.e, 2);
                    }
                    String M0 = wi6.M0(2131753893, null);
                    ArrayList arrayList2 = ocaVar.T1;
                    if (!ocaVar.l2 && !ocaVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + ocaVar.U0(false, arrayList, M0, arrayList2, z, ocaVar.j2, 3);
                    String M02 = wi6.M0(2131753892, null);
                    ArrayList arrayList3 = ocaVar.U1;
                    if (!ocaVar.s2 && !ocaVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + ocaVar.U0(false, arrayList, M02, arrayList3, z2, ocaVar.q2, 4);
                }
                int size = arrayList.size();
                if (!ocaVar.Q1 && TextUtils.isEmpty(ocaVar.h2) && !ocaVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(ocaVar.h2)) {
                        arrayList.add(c32.i(wi6.M0(2131747841, null), wi6.M0(2131747840, null)));
                    } else {
                        String M03 = wi6.M0(2131747840, null);
                        if (ocaVar.h2.length() >= 3) {
                            i2 = 2131747838;
                        } else {
                            i2 = 2131747839;
                        }
                        arrayList.add(c32.i(bm.W2(wi6.a0(null, null, i2, ocaVar.h2)), M03));
                    }
                }
                arrayList.add(ykc.E(null));
                arrayList.add(ykc.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                oca ocaVar2 = this.b;
                ArrayList arrayList4 = ocaVar2.U1;
                ocaVar2.r2 = false;
                ocaVar2.s2 = false;
                if (messages_botresults != null) {
                    pk7.u1(ocaVar2.a).m4(messages_botresults.users, false);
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
                                int i4 = ocaVar2.y2;
                                ocaVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = znc.h(ocaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new fc7(ocaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    ocaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(ocaVar2.p2)) {
                        z3 = true;
                    }
                    ocaVar2.q2 = z3;
                    ocaVar2.f2.O(true);
                    return;
                }
                ocaVar2.f2.O(true);
                return;
        }
    }
}
