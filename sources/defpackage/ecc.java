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
public final class ecc extends d6 {
    public final Context a;
    public final scc b;

    public ecc(scc sccVar, Context context) {
        this.b = sccVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        sbc sbcVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        pcc pccVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        scc sccVar = this.b;
        sbc sbcVar2 = sccVar.s;
        ArrayList arrayList = sccVar.b;
        HashSet hashSet = sccVar.b0;
        long j = sccVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                sccVar.E0();
                return;
            } else {
                sccVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                sbc sbcVar3 = sccVar.getMessagesController().j4;
                sbcVar3.getClass();
                TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
                tLMethod_channels_toggleViewForumAsMessages.channel = sbcVar3.getMessagesController().h1(j);
                tLMethod_channels_toggleViewForumAsMessages.enabled = true;
                sbcVar3.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new mca(sbcVar3, (byte) 14));
                sccVar.J = true;
                zv1 zv1Var = new zv1(j47.k(j, "chat_id"));
                zv1Var.Na = true;
                sccVar.presentFragment(zv1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = sccVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = sccVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    kp6 kp6Var = new kp6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            kp6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) sccVar).currentAccount;
                    ccc cccVar = new ccc(this, this.a, i2, kp6Var, N0.id, sccVar, j2);
                    cccVar.b2 = new f12(this, j2, (byte) 14);
                    cccVar.show();
                    return;
                }
                return;
            case 3:
                yac f0 = yac.f0(j, 0L);
                sccVar.presentFragment(f0);
                bm.h3(new tac(f0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    sccVar.D0 = true;
                    sccVar.O0 = true;
                    sbc sbcVar4 = sccVar.s;
                    long j3 = sccVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        sbcVar = sbcVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        sbcVar = sbcVar4;
                        i3 = intValue;
                        z = false;
                    }
                    sbcVar.u(j3, i3, z, sccVar);
                }
                sccVar.E0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    sccVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), sccVar.C0);
                }
                sccVar.E0();
                return;
            case 7:
                sccVar.F0(hashSet, new eyb(this, (byte) 15));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic g = sbcVar2.g(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (g != null) {
                        sccVar.getMessagesController().y3(-j, g.id);
                        pk7 messagesController = sccVar.getMessagesController();
                        long j4 = -j;
                        int i7 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.t3(j4, i7, 0, i4, false, g.id, 0, true, 0);
                        sccVar.getMessagesStorage().j2(g.top_message, 0, sccVar.a, g.id);
                    }
                }
                sccVar.E0();
                return;
            case 9:
            case 10:
                sccVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sbcVar2.A(intValue2, j, z2);
                }
                sccVar.E0();
                return;
            case 11:
                TLRPC.Chat M0 = sccVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(sccVar, false, M0, null, false, true, false, false, new n2a(this, M0, (byte) 17));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < sccVar.O.getChildCount()) {
                        View childAt = sccVar.O.getChildAt(i9);
                        if ((childAt instanceof pcc) && (tL_forumTopic = (pccVar = (pcc) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        pccVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((lcc) arrayList.get(i5)).c != null && ((lcc) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((lcc) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (sccVar.y <= 0) {
                        sccVar.F = true;
                        sccVar.E = (byte) 2;
                    }
                    sccVar.getMessagesController().j4.B(1, j, tL_forumTopic2.hidden);
                    if (pccVar != null) {
                        sccVar.d1 = pccVar;
                    }
                    int i10 = qcc.o3;
                    sccVar.O.J1(!tL_forumTopic2.hidden, pccVar);
                    sccVar.a1(true, true);
                    if (pccVar != null) {
                        pccVar.setTopicIcon(pccVar.c5);
                    }
                }
                sccVar.E0();
                return;
            case 14:
                if (bf2.N(sccVar.getMessagesController().M0(Long.valueOf(j)))) {
                    sp0 sp0Var = new sp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = sccVar.Y;
                    sp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        sp0Var.getMessagesController().G0().b(sp0Var.S, sp0Var.U, new jp0(sp0Var, (byte) 0));
                    }
                    sccVar.presentFragment(sp0Var);
                    return;
                }
                sccVar.getNotificationCenter().k(xw7.t3, Long.valueOf(-j));
                return;
            case 15:
                mm9.B0(-j, sccVar);
                return;
            default:
                return;
        }
    }
}
