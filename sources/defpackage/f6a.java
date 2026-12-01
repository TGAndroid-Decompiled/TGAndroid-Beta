package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class f6a implements ihc {
    public final byte a;
    public final i6a b;

    public f6a(i6a i6aVar, byte b) {
        this.a = b;
        this.b = i6aVar;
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
                lec lecVar = (lec) obj2;
                i6a i6aVar = this.b;
                ag7 ag7Var = i6aVar.V1;
                lecVar.G = true;
                int M = gl.M(64.0f);
                arrayList.add(cdc.D(gl.M(64.0f)));
                if (i6aVar.Q1 || i6aVar.Y1) {
                    M += i6aVar.T0(true, arrayList, ue6.M0(2131753890, null), i6aVar.S1, false, false, -1);
                }
                if (!i6aVar.Q1) {
                    if (TextUtils.isEmpty(i6aVar.h2) && !i6aVar.Y1) {
                        lecVar.V();
                        cdc c = cdc.c(1, 2131232034, ue6.M0(2131744255, null));
                        c.r = true;
                        arrayList.add(c);
                        lecVar.U();
                        M += gl.M(50.0f);
                    }
                    if (!i6aVar.Y1 && ag7Var != null) {
                        M += i6aVar.T0(true, arrayList, ue6.M0(2131753889, null), ag7Var.c, ag7Var.f, !ag7Var.e, 2);
                    }
                    String M0 = ue6.M0(2131753892, null);
                    ArrayList arrayList2 = i6aVar.T1;
                    if (!i6aVar.l2 && !i6aVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + i6aVar.T0(false, arrayList, M0, arrayList2, z, i6aVar.j2, 3);
                    String M02 = ue6.M0(2131753891, null);
                    ArrayList arrayList3 = i6aVar.U1;
                    if (!i6aVar.s2 && !i6aVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + i6aVar.T0(false, arrayList, M02, arrayList3, z2, i6aVar.q2, 4);
                }
                int size = arrayList.size();
                if (!i6aVar.Q1 && TextUtils.isEmpty(i6aVar.h2) && !i6aVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(i6aVar.h2)) {
                        arrayList.add(r22.i(ue6.M0(2131747967, null), ue6.M0(2131747966, null)));
                    } else {
                        String M03 = ue6.M0(2131747966, null);
                        if (i6aVar.h2.length() >= 3) {
                            i2 = 2131747964;
                        } else {
                            i2 = 2131747965;
                        }
                        arrayList.add(r22.i(gl.T2(ue6.a0(null, null, i2, i6aVar.h2)), M03));
                    }
                }
                arrayList.add(cdc.C(null));
                arrayList.add(cdc.D(Math.max(0, gl.M(24.0f) + (((gl.q.y - (gl.M(12.0f) + M)) - gl.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                i6a i6aVar2 = this.b;
                ArrayList arrayList4 = i6aVar2.U1;
                i6aVar2.r2 = false;
                i6aVar2.s2 = false;
                if (messages_botresults != null) {
                    fg7.s1(i6aVar2.a).j4(messages_botresults.users, false);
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
                                int i4 = i6aVar2.y2;
                                i6aVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = yfc.h(i6aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new z77(i6aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    i6aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(i6aVar2.p2)) {
                        z3 = true;
                    }
                    i6aVar2.q2 = z3;
                    i6aVar2.f2.O(true);
                    return;
                }
                i6aVar2.f2.O(true);
                return;
        }
    }
}
