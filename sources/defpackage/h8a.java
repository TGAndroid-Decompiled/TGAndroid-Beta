package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class h8a implements yjc {
    public final byte a;
    public final k8a b;

    public h8a(k8a k8aVar, byte b) {
        this.a = b;
        this.b = k8aVar;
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
                ahc ahcVar = (ahc) obj2;
                k8a k8aVar = this.b;
                fh7 fh7Var = k8aVar.V1;
                ahcVar.G = true;
                int M = pl.M(64.0f);
                arrayList.add(rfc.E(pl.M(64.0f)));
                if (k8aVar.Q1 || k8aVar.Y1) {
                    M += k8aVar.T0(true, arrayList, ag6.M0(2131753890, null), k8aVar.S1, false, false, -1);
                }
                if (!k8aVar.Q1) {
                    if (TextUtils.isEmpty(k8aVar.h2) && !k8aVar.Y1) {
                        ahcVar.V();
                        rfc c = rfc.c(1, 2131232034, ag6.M0(2131744204, null));
                        c.r = true;
                        arrayList.add(c);
                        ahcVar.U();
                        M += pl.M(50.0f);
                    }
                    if (!k8aVar.Y1 && fh7Var != null) {
                        M += k8aVar.T0(true, arrayList, ag6.M0(2131753889, null), fh7Var.c, fh7Var.f, !fh7Var.e, 2);
                    }
                    String M0 = ag6.M0(2131753892, null);
                    ArrayList arrayList2 = k8aVar.T1;
                    if (!k8aVar.l2 && !k8aVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + k8aVar.T0(false, arrayList, M0, arrayList2, z, k8aVar.j2, 3);
                    String M02 = ag6.M0(2131753891, null);
                    ArrayList arrayList3 = k8aVar.U1;
                    if (!k8aVar.s2 && !k8aVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + k8aVar.T0(false, arrayList, M02, arrayList3, z2, k8aVar.q2, 4);
                }
                int size = arrayList.size();
                if (!k8aVar.Q1 && TextUtils.isEmpty(k8aVar.h2) && !k8aVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(k8aVar.h2)) {
                        arrayList.add(e32.i(ag6.M0(2131747922, null), ag6.M0(2131747921, null)));
                    } else {
                        String M03 = ag6.M0(2131747921, null);
                        if (k8aVar.h2.length() >= 3) {
                            i2 = 2131747919;
                        } else {
                            i2 = 2131747920;
                        }
                        arrayList.add(e32.i(pl.U2(ag6.a0(null, null, i2, k8aVar.h2)), M03));
                    }
                }
                arrayList.add(rfc.D(null));
                arrayList.add(rfc.E(Math.max(0, pl.M(24.0f) + (((pl.q.y - (pl.M(12.0f) + M)) - pl.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                k8a k8aVar2 = this.b;
                ArrayList arrayList4 = k8aVar2.U1;
                k8aVar2.r2 = false;
                k8aVar2.s2 = false;
                if (messages_botresults != null) {
                    kh7.s1(k8aVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = k8aVar2.y2;
                                k8aVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = nic.h(k8aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new e97(k8aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    k8aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(k8aVar2.p2)) {
                        z3 = true;
                    }
                    k8aVar2.q2 = z3;
                    k8aVar2.f2.O(true);
                    return;
                }
                k8aVar2.f2.O(true);
                return;
        }
    }
}
