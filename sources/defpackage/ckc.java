package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_toggleViewForumAsMessages;
import org.telegram.ui.ActionBar.e;
public final class ckc extends d6 {
    public final Context a;
    public final qkc b;

    public ckc(qkc qkcVar, Context context) {
        this.b = qkcVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        qjc qjcVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        nkc nkcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        qkc qkcVar = this.b;
        qjc qjcVar2 = qkcVar.s;
        ArrayList arrayList = qkcVar.b;
        HashSet hashSet = qkcVar.e0;
        long j = qkcVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                qkcVar.L0();
                return;
            } else {
                qkcVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                qjc qjcVar3 = qkcVar.getMessagesController().m4;
                qjcVar3.getClass();
                TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
                tLMethod_channels_toggleViewForumAsMessages.channel = qjcVar3.getMessagesController().i1(j);
                tLMethod_channels_toggleViewForumAsMessages.enabled = true;
                qjcVar3.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aka(qjcVar3, (byte) 14));
                qkcVar.M = true;
                yx1 yx1Var = new yx1(yz6.i(j, "chat_id"));
                yx1Var.Ra = true;
                qkcVar.presentFragment(yx1Var);
                return;
            case 2:
                TLRPC.ChatFull O0 = qkcVar.getMessagesController().O0(j);
                TLRPC.ChatFull chatFull = qkcVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    O0.participants = chatParticipants;
                }
                if (O0 != null) {
                    mv6 mv6Var = new mv6();
                    if (O0.participants != null) {
                        while (i5 < O0.participants.participants.size()) {
                            mv6Var.k(O0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = O0.id;
                    i2 = ((e) qkcVar).currentAccount;
                    akc akcVar = new akc(this, this.a, i2, mv6Var, O0.id, qkcVar, j2);
                    akcVar.e2 = new l32(this, j2, (byte) 15);
                    akcVar.show();
                    return;
                }
                return;
            case 3:
                wic m0 = wic.m0(j, 0L);
                qkcVar.presentFragment(m0);
                cn.h3(new ric(m0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    qkcVar.G0 = true;
                    qkcVar.R0 = true;
                    qjc qjcVar4 = qkcVar.s;
                    long j3 = qkcVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        qjcVar = qjcVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        qjcVar = qjcVar4;
                        i3 = intValue;
                        z = false;
                    }
                    qjcVar.u(j3, i3, z, qkcVar);
                }
                qkcVar.L0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    qkcVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), qkcVar.F0);
                }
                qkcVar.L0();
                return;
            case 7:
                qkcVar.M0(hashSet, new vub(this, (byte) 26));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic g = qjcVar2.g(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (g != null) {
                        qkcVar.getMessagesController().A3(-j, g.id);
                        pq7 messagesController = qkcVar.getMessagesController();
                        long j4 = -j;
                        int i7 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.v3(j4, i7, 0, i4, false, g.id, 0, true, 0);
                        qkcVar.getMessagesStorage().j2(g.top_message, 0, qkcVar.a, g.id);
                    }
                }
                qkcVar.L0();
                return;
            case 9:
            case 10:
                qkcVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qjcVar2.A(intValue2, j, z2);
                }
                qkcVar.L0();
                return;
            case 11:
                TLRPC.Chat N0 = qkcVar.getMessagesController().N0(Long.valueOf(j));
                el.r(qkcVar, false, N0, null, false, true, false, false, new l9a(this, N0, (byte) 18));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < qkcVar.R.getChildCount()) {
                        View childAt = qkcVar.R.getChildAt(i9);
                        if ((childAt instanceof nkc) && (tL_forumTopic = (nkcVar = (nkc) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        nkcVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((jkc) arrayList.get(i5)).c != null && ((jkc) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((jkc) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (qkcVar.y <= 0) {
                        qkcVar.I = true;
                        qkcVar.H = (byte) 2;
                    }
                    qkcVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (nkcVar != null) {
                        qkcVar.g1 = nkcVar;
                    }
                    int i10 = okc.r3;
                    qkcVar.R.J1(!tL_forumTopic2.hidden, nkcVar);
                    qkcVar.h1(true, true);
                    if (nkcVar != null) {
                        nkcVar.setTopicIcon(nkcVar.f5);
                    }
                }
                qkcVar.L0();
                return;
            case 14:
                if (hh2.N(qkcVar.getMessagesController().N0(Long.valueOf(j)))) {
                    kr0 kr0Var = new kr0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = qkcVar.b0;
                    kr0Var.X = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        kr0Var.getMessagesController().H0().b(kr0Var.V, kr0Var.X, new br0(kr0Var, (byte) 0));
                    }
                    qkcVar.presentFragment(kr0Var);
                    return;
                }
                qkcVar.getNotificationCenter().k(j38.t3, Long.valueOf(-j));
                return;
            case 15:
                gt9.B0(-j, qkcVar);
                return;
            default:
                return;
        }
    }
}
