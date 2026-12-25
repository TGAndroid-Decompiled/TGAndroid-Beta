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
public final class sic extends d6 {
    public final Context a;
    public final gjc b;

    public sic(gjc gjcVar, Context context) {
        this.b = gjcVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        gic gicVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        djc djcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        gjc gjcVar = this.b;
        gic gicVar2 = gjcVar.s;
        ArrayList arrayList = gjcVar.b;
        HashSet hashSet = gjcVar.e0;
        long j = gjcVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                gjcVar.L0();
                return;
            } else {
                gjcVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                gic gicVar3 = gjcVar.getMessagesController().m4;
                gicVar3.getClass();
                TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
                tLMethod_channels_toggleViewForumAsMessages.channel = gicVar3.getMessagesController().j1(j);
                tLMethod_channels_toggleViewForumAsMessages.enabled = true;
                gicVar3.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aja(gicVar3, (byte) 14));
                gjcVar.M = true;
                wx1 wx1Var = new wx1(jz6.j(j, "chat_id"));
                wx1Var.Ra = true;
                gjcVar.presentFragment(wx1Var);
                return;
            case 2:
                TLRPC.ChatFull P0 = gjcVar.getMessagesController().P0(j);
                TLRPC.ChatFull chatFull = gjcVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    P0.participants = chatParticipants;
                }
                if (P0 != null) {
                    jv6 jv6Var = new jv6();
                    if (P0.participants != null) {
                        while (i5 < P0.participants.participants.size()) {
                            jv6Var.k(P0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) gjcVar).currentAccount;
                    qic qicVar = new qic(this, this.a, i2, jv6Var, P0.id, gjcVar, j2);
                    qicVar.e2 = new j32(this, j2, (byte) 14);
                    qicVar.show();
                    return;
                }
                return;
            case 3:
                mhc m0 = mhc.m0(j, 0L);
                gjcVar.presentFragment(m0);
                cn.h3(new hhc(m0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    gjcVar.G0 = true;
                    gjcVar.R0 = true;
                    gic gicVar4 = gjcVar.s;
                    long j3 = gjcVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        gicVar = gicVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        gicVar = gicVar4;
                        i3 = intValue;
                        z = false;
                    }
                    gicVar.u(j3, i3, z, gjcVar);
                }
                gjcVar.L0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    gjcVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), gjcVar.F0);
                }
                gjcVar.L0();
                return;
            case 7:
                gjcVar.M0(hashSet, new tsb(this, (byte) 28));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic g = gicVar2.g(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (g != null) {
                        gjcVar.getMessagesController().B3(-j, g.id);
                        cq7 messagesController = gjcVar.getMessagesController();
                        long j4 = -j;
                        int i7 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.w3(j4, i7, 0, i4, false, g.id, 0, true, 0);
                        gjcVar.getMessagesStorage().j2(g.top_message, 0, gjcVar.a, g.id);
                    }
                }
                gjcVar.L0();
                return;
            case 9:
            case 10:
                gjcVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gicVar2.A(intValue2, j, z2);
                }
                gjcVar.L0();
                return;
            case 11:
                TLRPC.Chat O0 = gjcVar.getMessagesController().O0(Long.valueOf(j));
                el.r(gjcVar, false, O0, null, false, true, false, false, new l8a(this, O0, (byte) 18));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < gjcVar.R.getChildCount()) {
                        View childAt = gjcVar.R.getChildAt(i9);
                        if ((childAt instanceof djc) && (tL_forumTopic = (djcVar = (djc) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        djcVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((zic) arrayList.get(i5)).c != null && ((zic) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((zic) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (gjcVar.y <= 0) {
                        gjcVar.I = true;
                        gjcVar.H = (byte) 2;
                    }
                    gjcVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (djcVar != null) {
                        gjcVar.g1 = djcVar;
                    }
                    int i10 = ejc.r3;
                    gjcVar.R.K1(!tL_forumTopic2.hidden, djcVar);
                    gjcVar.h1(true, true);
                    if (djcVar != null) {
                        djcVar.setTopicIcon(djcVar.f5);
                    }
                }
                gjcVar.L0();
                return;
            case 14:
                if (fh2.N(gjcVar.getMessagesController().O0(Long.valueOf(j)))) {
                    jr0 jr0Var = new jr0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = gjcVar.b0;
                    jr0Var.X = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        jr0Var.getMessagesController().I0().b(jr0Var.V, jr0Var.X, new ar0(jr0Var, (byte) 0));
                    }
                    gjcVar.presentFragment(jr0Var);
                    return;
                }
                gjcVar.getNotificationCenter().k(v28.t3, Long.valueOf(-j));
                return;
            case 15:
                gs9.B0(-j, gjcVar);
                return;
            default:
                return;
        }
    }
}
