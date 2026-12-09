package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class r7c extends d6 {
    public final Context a;
    public final f8c b;

    public r7c(f8c f8cVar, Context context) {
        this.b = f8cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        f7c f7cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        c8c c8cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        f8c f8cVar = this.b;
        f7c f7cVar2 = f8cVar.s;
        ArrayList arrayList = f8cVar.b;
        HashSet hashSet = f8cVar.b0;
        long j = f8cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                f8cVar.D0();
                return;
            } else {
                f8cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                f7c f7cVar3 = f8cVar.getMessagesController().j4;
                f7cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = f7cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                f7cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new uu9(f7cVar3, (byte) 16));
                f8cVar.J = true;
                kw1 kw1Var = new kw1(j07.k(j, "chat_id"));
                kw1Var.Ia = true;
                f8cVar.presentFragment(kw1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = f8cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = f8cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    wn6 wn6Var = new wn6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            wn6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) f8cVar).currentAccount;
                    p7c p7cVar = new p7c(this, this.a, i2, wn6Var, N0.id, f8cVar, j2);
                    p7cVar.b2 = new q12(this, j2, (byte) 13);
                    p7cVar.show();
                    return;
                }
                return;
            case 3:
                l6c f0 = l6c.f0(j, 0L);
                f8cVar.presentFragment(f0);
                bm.g3(new g6c(f0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    f8cVar.D0 = true;
                    f8cVar.O0 = true;
                    f7c f7cVar4 = f8cVar.s;
                    long j3 = f8cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        f7cVar = f7cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        f7cVar = f7cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    f7cVar.t(j3, i3, z, f8cVar);
                }
                f8cVar.D0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f8cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), f8cVar.C0);
                }
                f8cVar.D0();
                return;
            case 7:
                f8cVar.E0(hashSet, new psb(this, (byte) 16));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = f7cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        f8cVar.getMessagesController().w3(-j, f.id);
                        xi7 messagesController = f8cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        f8cVar.getMessagesStorage().g2(f.top_message, 0, f8cVar.a, f.id);
                    }
                }
                f8cVar.D0();
                return;
            case 9:
            case 10:
                f8cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f7cVar2.z(intValue2, j, z2);
                }
                f8cVar.D0();
                return;
            case 11:
                TLRPC.Chat M0 = f8cVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(f8cVar, false, M0, null, false, true, false, false, new v7a(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < f8cVar.O.getChildCount()) {
                        View childAt = f8cVar.O.getChildAt(i9);
                        if ((childAt instanceof c8c) && (tL_forumTopic = (c8cVar = (c8c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        c8cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((y7c) arrayList.get(i5)).c != null && ((y7c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((y7c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (f8cVar.y <= 0) {
                        f8cVar.F = true;
                        f8cVar.E = (byte) 2;
                    }
                    f8cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (c8cVar != null) {
                        f8cVar.d1 = c8cVar;
                    }
                    int i10 = d8c.p3;
                    f8cVar.O.I1(!tL_forumTopic2.hidden, c8cVar);
                    f8cVar.Z0(true, true);
                    if (c8cVar != null) {
                        c8cVar.setTopicIcon(c8cVar.c5);
                    }
                }
                f8cVar.D0();
                return;
            case 14:
                if (we2.N(f8cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    tp0 tp0Var = new tp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = f8cVar.Y;
                    tp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        tp0Var.getMessagesController().G0().b(tp0Var.S, tp0Var.U, new kp0(tp0Var, (byte) 0));
                    }
                    f8cVar.presentFragment(tp0Var);
                    return;
                }
                f8cVar.getNotificationCenter().k(dv7.q3, Long.valueOf(-j));
                return;
            case 15:
                tj9.A0(-j, f8cVar);
                return;
            default:
                return;
        }
    }
}
