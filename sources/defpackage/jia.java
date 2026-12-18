package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class jia implements rvc {
    public final byte a;
    public final mia b;

    public jia(mia miaVar, byte b) {
        this.a = b;
        this.b = miaVar;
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
                ksc kscVar = (ksc) obj2;
                mia miaVar = this.b;
                zo7 zo7Var = miaVar.Y1;
                kscVar.J = true;
                int M = cm.M(64.0f);
                arrayList.add(zqc.F(cm.M(64.0f)));
                if (miaVar.T1 || miaVar.b2) {
                    M += miaVar.T0(true, arrayList, on6.M0(2131753891, null), miaVar.V1, false, false, -1);
                }
                if (!miaVar.T1) {
                    if (TextUtils.isEmpty(miaVar.k2) && !miaVar.b2) {
                        kscVar.V();
                        zqc c = zqc.c(1, 2131232040, on6.M0(2131744130, null));
                        c.r = true;
                        arrayList.add(c);
                        kscVar.U();
                        M += cm.M(50.0f);
                    }
                    if (!miaVar.b2 && zo7Var != null) {
                        M += miaVar.T0(true, arrayList, on6.M0(2131753890, null), zo7Var.c, zo7Var.f, !zo7Var.e, 2);
                    }
                    String M0 = on6.M0(2131753893, null);
                    ArrayList arrayList2 = miaVar.W1;
                    if (!miaVar.o2 && !miaVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + miaVar.T0(false, arrayList, M0, arrayList2, z, miaVar.m2, 3);
                    String M02 = on6.M0(2131753892, null);
                    ArrayList arrayList3 = miaVar.X1;
                    if (!miaVar.v2 && !miaVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + miaVar.T0(false, arrayList, M02, arrayList3, z2, miaVar.t2, 4);
                }
                int size = arrayList.size();
                if (!miaVar.T1 && TextUtils.isEmpty(miaVar.k2) && !miaVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(miaVar.k2)) {
                        arrayList.add(l42.i(on6.M0(2131747854, null), on6.M0(2131747853, null)));
                    } else {
                        String M03 = on6.M0(2131747853, null);
                        if (miaVar.k2.length() >= 3) {
                            i2 = 2131747851;
                        } else {
                            i2 = 2131747852;
                        }
                        arrayList.add(l42.i(cm.V2(on6.a0(null, null, i2, miaVar.k2)), M03));
                    }
                }
                arrayList.add(zqc.E(null));
                arrayList.add(zqc.F(Math.max(0, cm.M(24.0f) + (((cm.q.y - (cm.M(12.0f) + M)) - cm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                mia miaVar2 = this.b;
                ArrayList arrayList4 = miaVar2.X1;
                miaVar2.u2 = false;
                miaVar2.v2 = false;
                if (messages_botresults != null) {
                    ep7.s1(miaVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = miaVar2.B2;
                                miaVar2.B2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ztc.h(miaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new ug7(miaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    miaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(miaVar2.s2)) {
                        z3 = true;
                    }
                    miaVar2.t2 = z3;
                    miaVar2.i2.O(true);
                    return;
                }
                miaVar2.i2.O(true);
                return;
        }
    }
}
