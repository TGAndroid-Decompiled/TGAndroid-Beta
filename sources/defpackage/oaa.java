package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class oaa implements smc {
    public final byte a;
    public final raa b;

    public oaa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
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
                tjc tjcVar = (tjc) obj2;
                raa raaVar = this.b;
                hj7 hj7Var = raaVar.V1;
                tjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(iic.F(bm.M(64.0f)));
                if (raaVar.Q1 || raaVar.Y1) {
                    M += raaVar.T0(true, arrayList, ii6.M0(2131753891, null), raaVar.S1, false, false, -1);
                }
                if (!raaVar.Q1) {
                    if (TextUtils.isEmpty(raaVar.h2) && !raaVar.Y1) {
                        tjcVar.V();
                        iic c = iic.c(1, 2131232036, ii6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        tjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!raaVar.Y1 && hj7Var != null) {
                        M += raaVar.T0(true, arrayList, ii6.M0(2131753890, null), hj7Var.c, hj7Var.f, !hj7Var.e, 2);
                    }
                    String M0 = ii6.M0(2131753893, null);
                    ArrayList arrayList2 = raaVar.T1;
                    if (!raaVar.l2 && !raaVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + raaVar.T0(false, arrayList, M0, arrayList2, z, raaVar.j2, 3);
                    String M02 = ii6.M0(2131753892, null);
                    ArrayList arrayList3 = raaVar.U1;
                    if (!raaVar.s2 && !raaVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + raaVar.T0(false, arrayList, M02, arrayList3, z2, raaVar.q2, 4);
                }
                int size = arrayList.size();
                if (!raaVar.Q1 && TextUtils.isEmpty(raaVar.h2) && !raaVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(raaVar.h2)) {
                        arrayList.add(j32.i(ii6.M0(2131747890, null), ii6.M0(2131747889, null)));
                    } else {
                        String M03 = ii6.M0(2131747889, null);
                        if (raaVar.h2.length() >= 3) {
                            i2 = 2131747887;
                        } else {
                            i2 = 2131747888;
                        }
                        arrayList.add(j32.i(bm.V2(ii6.a0(null, null, i2, raaVar.h2)), M03));
                    }
                }
                arrayList.add(iic.E(null));
                arrayList.add(iic.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                raa raaVar2 = this.b;
                ArrayList arrayList4 = raaVar2.U1;
                raaVar2.r2 = false;
                raaVar2.s2 = false;
                if (messages_botresults != null) {
                    mj7.s1(raaVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = raaVar2.y2;
                                raaVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(raaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new bb7(raaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    raaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(raaVar2.p2)) {
                        z3 = true;
                    }
                    raaVar2.q2 = z3;
                    raaVar2.f2.O(true);
                    return;
                }
                raaVar2.f2.O(true);
                return;
        }
    }
}
