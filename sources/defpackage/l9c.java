package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class l9c extends d6 {
    public final Context a;
    public final z9c b;

    public l9c(z9c z9cVar, Context context) {
        this.b = z9cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        z8c z8cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        w9c w9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        z9c z9cVar = this.b;
        z8c z8cVar2 = z9cVar.s;
        ArrayList arrayList = z9cVar.b;
        HashSet hashSet = z9cVar.b0;
        long j = z9cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                z9cVar.E0();
                return;
            } else {
                z9cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                z8c z8cVar3 = z9cVar.getMessagesController().j4;
                z8cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = z8cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                z8cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new uv9(z8cVar3, (byte) 16));
                z9cVar.J = true;
                gw1 gw1Var = new gw1(d37.k(j, "chat_id"));
                gw1Var.La = true;
                z9cVar.presentFragment(gw1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = z9cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = z9cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    to6 to6Var = new to6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            to6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) z9cVar).currentAccount;
                    j9c j9cVar = new j9c(this, this.a, i2, to6Var, N0.id, z9cVar, j2);
                    j9cVar.b2 = new m12(this, j2, (byte) 13);
                    j9cVar.show();
                    return;
                }
                return;
            case 3:
                f8c g0 = f8c.g0(j, 0L);
                z9cVar.presentFragment(g0);
                bm.g3(new a8c(g0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    z9cVar.D0 = true;
                    z9cVar.O0 = true;
                    z8c z8cVar4 = z9cVar.s;
                    long j3 = z9cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        z8cVar = z8cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        z8cVar = z8cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    z8cVar.t(j3, i3, z, z9cVar);
                }
                z9cVar.E0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z9cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), z9cVar.C0);
                }
                z9cVar.E0();
                return;
            case 7:
                z9cVar.F0(hashSet, new cub(this, (byte) 17));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = z8cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        z9cVar.getMessagesController().w3(-j, f.id);
                        lj7 messagesController = z9cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        z9cVar.getMessagesStorage().j2(f.top_message, 0, z9cVar.a, f.id);
                    }
                }
                z9cVar.E0();
                return;
            case 9:
            case 10:
                z9cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8cVar2.z(intValue2, j, z2);
                }
                z9cVar.E0();
                return;
            case 11:
                TLRPC.Chat M0 = z9cVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(z9cVar, false, M0, null, false, true, false, false, new x0a(this, M0, (byte) 17));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < z9cVar.O.getChildCount()) {
                        View childAt = z9cVar.O.getChildAt(i9);
                        if ((childAt instanceof w9c) && (tL_forumTopic = (w9cVar = (w9c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        w9cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((s9c) arrayList.get(i5)).c != null && ((s9c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((s9c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (z9cVar.y <= 0) {
                        z9cVar.F = true;
                        z9cVar.E = (byte) 2;
                    }
                    z9cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (w9cVar != null) {
                        z9cVar.d1 = w9cVar;
                    }
                    int i10 = x9c.p3;
                    z9cVar.O.I1(!tL_forumTopic2.hidden, w9cVar);
                    z9cVar.a1(true, true);
                    if (w9cVar != null) {
                        w9cVar.setTopicIcon(w9cVar.c5);
                    }
                }
                z9cVar.E0();
                return;
            case 14:
                if (bf2.N(z9cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z9cVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    z9cVar.presentFragment(up0Var);
                    return;
                }
                z9cVar.getNotificationCenter().k(rv7.q3, Long.valueOf(-j));
                return;
            case 15:
                ok9.A0(-j, z9cVar);
                return;
            default:
                return;
        }
    }
}
