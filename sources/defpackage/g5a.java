package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class g5a implements ggc {
    public final byte a;
    public final j5a b;

    public g5a(j5a j5aVar, byte b) {
        this.a = b;
        this.b = j5aVar;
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
                jdc jdcVar = (jdc) obj2;
                j5a j5aVar = this.b;
                ze7 ze7Var = j5aVar.Z1;
                jdcVar.G = true;
                int M = hl.M(64.0f);
                arrayList.add(acc.D(hl.M(64.0f)));
                if (j5aVar.U1 || j5aVar.c2) {
                    M += j5aVar.Z0(true, arrayList, xd6.M0(2131753890, null), j5aVar.W1, false, false, -1);
                }
                if (!j5aVar.U1) {
                    if (TextUtils.isEmpty(j5aVar.l2) && !j5aVar.c2) {
                        jdcVar.V();
                        acc c = acc.c(1, 2131232034, xd6.M0(2131744255, null));
                        c.r = true;
                        arrayList.add(c);
                        jdcVar.U();
                        M += hl.M(50.0f);
                    }
                    if (!j5aVar.c2 && ze7Var != null) {
                        M += j5aVar.Z0(true, arrayList, xd6.M0(2131753889, null), ze7Var.c, ze7Var.f, !ze7Var.e, 2);
                    }
                    String M0 = xd6.M0(2131753892, null);
                    ArrayList arrayList2 = j5aVar.X1;
                    if (!j5aVar.p2 && !j5aVar.o2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int Z0 = M + j5aVar.Z0(false, arrayList, M0, arrayList2, z, j5aVar.n2, 3);
                    String M02 = xd6.M0(2131753891, null);
                    ArrayList arrayList3 = j5aVar.Y1;
                    if (!j5aVar.w2 && !j5aVar.v2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = Z0 + j5aVar.Z0(false, arrayList, M02, arrayList3, z2, j5aVar.u2, 4);
                }
                int size = arrayList.size();
                if (!j5aVar.U1 && TextUtils.isEmpty(j5aVar.l2) && !j5aVar.c2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(j5aVar.l2)) {
                        arrayList.add(a22.i(xd6.M0(2131747967, null), xd6.M0(2131747966, null)));
                    } else {
                        String M03 = xd6.M0(2131747966, null);
                        if (j5aVar.l2.length() >= 3) {
                            i2 = 2131747964;
                        } else {
                            i2 = 2131747965;
                        }
                        arrayList.add(a22.i(hl.T2(xd6.a0(null, null, i2, j5aVar.l2)), M03));
                    }
                }
                arrayList.add(acc.C(null));
                arrayList.add(acc.D(Math.max(0, hl.M(24.0f) + (((hl.q.y - (hl.M(12.0f) + M)) - hl.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                j5a j5aVar2 = this.b;
                ArrayList arrayList4 = j5aVar2.Y1;
                j5aVar2.v2 = false;
                j5aVar2.w2 = false;
                if (messages_botresults != null) {
                    ef7.s1(j5aVar2.a).j4(messages_botresults.users, false);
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
                                int i4 = j5aVar2.C2;
                                j5aVar2.C2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = wec.h(j5aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new a77(j5aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    j5aVar2.t2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(j5aVar2.t2)) {
                        z3 = true;
                    }
                    j5aVar2.u2 = z3;
                    j5aVar2.j2.O(true);
                    return;
                }
                j5aVar2.j2.O(true);
                return;
        }
    }
}
