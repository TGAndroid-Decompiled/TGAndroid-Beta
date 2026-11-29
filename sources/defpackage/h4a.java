package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class h4a implements kfc {
    public final byte a;
    public final k4a b;

    public h4a(k4a k4aVar, byte b) {
        this.a = b;
        this.b = k4aVar;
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
                ncc nccVar = (ncc) obj2;
                k4a k4aVar = this.b;
                te7 te7Var = k4aVar.Z1;
                nccVar.G = true;
                int L = hm.L(64.0f);
                arrayList.add(ebc.D(hm.L(64.0f)));
                if (k4aVar.U1 || k4aVar.c2) {
                    L += k4aVar.Z0(true, arrayList, nd6.M0(2131753866, null), k4aVar.W1, false, false, -1);
                }
                if (!k4aVar.U1) {
                    if (TextUtils.isEmpty(k4aVar.l2) && !k4aVar.c2) {
                        nccVar.V();
                        ebc c = ebc.c(1, 2131232032, nd6.M0(2131744231, null));
                        c.r = true;
                        arrayList.add(c);
                        nccVar.U();
                        L += hm.L(50.0f);
                    }
                    if (!k4aVar.c2 && te7Var != null) {
                        L += k4aVar.Z0(true, arrayList, nd6.M0(2131753865, null), te7Var.c, te7Var.f, !te7Var.e, 2);
                    }
                    String M0 = nd6.M0(2131753868, null);
                    ArrayList arrayList2 = k4aVar.X1;
                    if (!k4aVar.p2 && !k4aVar.o2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int Z0 = L + k4aVar.Z0(false, arrayList, M0, arrayList2, z, k4aVar.n2, 3);
                    String M02 = nd6.M0(2131753867, null);
                    ArrayList arrayList3 = k4aVar.Y1;
                    if (!k4aVar.w2 && !k4aVar.v2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    L = Z0 + k4aVar.Z0(false, arrayList, M02, arrayList3, z2, k4aVar.u2, 4);
                }
                int size = arrayList.size();
                if (!k4aVar.U1 && TextUtils.isEmpty(k4aVar.l2) && !k4aVar.c2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(k4aVar.l2)) {
                        arrayList.add(w22.i(nd6.M0(2131747943, null), nd6.M0(2131747942, null)));
                    } else {
                        String M03 = nd6.M0(2131747942, null);
                        if (k4aVar.l2.length() >= 3) {
                            i2 = 2131747940;
                        } else {
                            i2 = 2131747941;
                        }
                        arrayList.add(w22.i(hm.S2(nd6.a0(null, null, i2, k4aVar.l2)), M03));
                    }
                }
                arrayList.add(ebc.C(null));
                arrayList.add(ebc.D(Math.max(0, hm.L(24.0f) + (((hm.q.y - (hm.L(12.0f) + L)) - hm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                k4a k4aVar2 = this.b;
                ArrayList arrayList4 = k4aVar2.Y1;
                k4aVar2.v2 = false;
                k4aVar2.w2 = false;
                if (messages_botresults != null) {
                    ye7.t1(k4aVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = k4aVar2.C2;
                                k4aVar2.C2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(k4aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new s67(k4aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    k4aVar2.t2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(k4aVar2.t2)) {
                        z3 = true;
                    }
                    k4aVar2.u2 = z3;
                    k4aVar2.j2.O(true);
                    return;
                }
                k4aVar2.j2.O(true);
                return;
        }
    }
}
