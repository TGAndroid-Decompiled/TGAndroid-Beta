package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class l7c extends d6 {
    public final Context a;
    public final z7c b;

    public l7c(z7c z7cVar, Context context) {
        this.b = z7cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        z6c z6cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        w7c w7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        z7c z7cVar = this.b;
        z6c z6cVar2 = z7cVar.s;
        ArrayList arrayList = z7cVar.b;
        HashSet hashSet = z7cVar.b0;
        long j = z7cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                z7cVar.E0();
                return;
            } else {
                z7cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                z6c z6cVar3 = z7cVar.getMessagesController().j4;
                z6cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = z6cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                z6cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new lu9(z6cVar3, (byte) 16));
                z7cVar.J = true;
                hw1 hw1Var = new hw1(xz6.k(j, "chat_id"));
                hw1Var.Ma = true;
                z7cVar.presentFragment(hw1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = z7cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = z7cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    vn6 vn6Var = new vn6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            vn6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) z7cVar).currentAccount;
                    j7c j7cVar = new j7c(this, this.a, i2, vn6Var, N0.id, z7cVar, j2);
                    j7cVar.b2 = new m12(this, j2, (byte) 13);
                    j7cVar.show();
                    return;
                }
                return;
            case 3:
                f6c g0 = f6c.g0(j, 0L);
                z7cVar.presentFragment(g0);
                am.g3(new a6c(g0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    z7cVar.D0 = true;
                    z7cVar.O0 = true;
                    z6c z6cVar4 = z7cVar.s;
                    long j3 = z7cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        z6cVar = z6cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        z6cVar = z6cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    z6cVar.t(j3, i3, z, z7cVar);
                }
                z7cVar.E0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z7cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), z7cVar.C0);
                }
                z7cVar.E0();
                return;
            case 7:
                z7cVar.F0(hashSet, new hub(this, (byte) 14));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = z6cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        z7cVar.getMessagesController().w3(-j, f.id);
                        li7 messagesController = z7cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        z7cVar.getMessagesStorage().g2(f.top_message, 0, z7cVar.a, f.id);
                    }
                }
                z7cVar.E0();
                return;
            case 9:
            case 10:
                z7cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z6cVar2.z(intValue2, j, z2);
                }
                z7cVar.E0();
                return;
            case 11:
                TLRPC.Chat M0 = z7cVar.getMessagesController().M0(Long.valueOf(j));
                ck.r(z7cVar, false, M0, null, false, true, false, false, new n4a(this, M0, (byte) 15));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < z7cVar.O.getChildCount()) {
                        View childAt = z7cVar.O.getChildAt(i9);
                        if ((childAt instanceof w7c) && (tL_forumTopic = (w7cVar = (w7c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        w7cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((s7c) arrayList.get(i5)).c != null && ((s7c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((s7c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (z7cVar.y <= 0) {
                        z7cVar.F = true;
                        z7cVar.E = (byte) 2;
                    }
                    z7cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (w7cVar != null) {
                        z7cVar.d1 = w7cVar;
                    }
                    int i10 = x7c.p3;
                    z7cVar.O.I1(!tL_forumTopic2.hidden, w7cVar);
                    z7cVar.a1(true, true);
                    if (w7cVar != null) {
                        w7cVar.setTopicIcon(w7cVar.c5);
                    }
                }
                z7cVar.E0();
                return;
            case 14:
                if (ve2.N(z7cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z7cVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    z7cVar.presentFragment(up0Var);
                    return;
                }
                z7cVar.getNotificationCenter().k(ru7.q3, Long.valueOf(-j));
                return;
            case 15:
                kj9.A0(-j, z7cVar);
                return;
            default:
                return;
        }
    }
}
