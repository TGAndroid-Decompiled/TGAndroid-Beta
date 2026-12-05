package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class q6c extends d6 {
    public final Context a;
    public final f7c b;

    public q6c(f7c f7cVar, Context context) {
        this.b = f7cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        e6c e6cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        c7c c7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        f7c f7cVar = this.b;
        e6c e6cVar2 = f7cVar.s;
        ArrayList arrayList = f7cVar.b;
        HashSet hashSet = f7cVar.b0;
        long j = f7cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                f7cVar.D0();
                return;
            } else {
                f7cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                e6c e6cVar3 = f7cVar.getMessagesController().j4;
                e6cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = e6cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                e6cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new lt9(e6cVar3, (byte) 17));
                f7cVar.J = true;
                bw1 bw1Var = new bw1(wx6.k(j, "chat_id"));
                bw1Var.Ia = true;
                f7cVar.presentFragment(bw1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = f7cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = f7cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    lm6 lm6Var = new lm6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            lm6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) f7cVar).currentAccount;
                    o6c o6cVar = new o6c(this, this.a, i2, lm6Var, N0.id, f7cVar, j2);
                    o6cVar.b2 = new h12(this, j2, (byte) 13);
                    o6cVar.show();
                    return;
                }
                return;
            case 3:
                k5c f0 = k5c.f0(j, 0L);
                f7cVar.presentFragment(f0);
                pl.f3(new f5c(f0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    f7cVar.D0 = true;
                    f7cVar.O0 = true;
                    e6c e6cVar4 = f7cVar.s;
                    long j3 = f7cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        e6cVar = e6cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        e6cVar = e6cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    e6cVar.t(j3, i3, z, f7cVar);
                }
                f7cVar.D0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f7cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), f7cVar.C0);
                }
                f7cVar.D0();
                return;
            case 7:
                f7cVar.E0(hashSet, new pub(this, (byte) 10));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = e6cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        f7cVar.getMessagesController().w3(-j, f.id);
                        kh7 messagesController = f7cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        f7cVar.getMessagesStorage().g2(f.top_message, 0, f7cVar.a, f.id);
                    }
                }
                f7cVar.D0();
                return;
            case 9:
            case 10:
                f7cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e6cVar2.z(intValue2, j, z2);
                }
                f7cVar.D0();
                return;
            case 11:
                TLRPC.Chat M0 = f7cVar.getMessagesController().M0(Long.valueOf(j));
                rj.r(f7cVar, false, M0, null, false, true, false, false, new q3a(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < f7cVar.O.getChildCount()) {
                        View childAt = f7cVar.O.getChildAt(i9);
                        if ((childAt instanceof c7c) && (tL_forumTopic = (c7cVar = (c7c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        c7cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((x6c) arrayList.get(i5)).c != null && ((x6c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((x6c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (f7cVar.y <= 0) {
                        f7cVar.F = true;
                        f7cVar.E = (byte) 2;
                    }
                    f7cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (c7cVar != null) {
                        f7cVar.d1 = c7cVar;
                    }
                    int i10 = d7c.o3;
                    f7cVar.O.H1(!tL_forumTopic2.hidden, c7cVar);
                    f7cVar.Z0(true, true);
                    if (c7cVar != null) {
                        c7cVar.setTopicIcon(c7cVar.d5);
                    }
                }
                f7cVar.D0();
                return;
            case 14:
                if (ne2.N(f7cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    jp0 jp0Var = new jp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = f7cVar.Y;
                    jp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        jp0Var.getMessagesController().G0().b(jp0Var.S, jp0Var.U, new ap0(jp0Var, (byte) 0));
                    }
                    f7cVar.presentFragment(jp0Var);
                    return;
                }
                f7cVar.getNotificationCenter().k(rt7.q3, Long.valueOf(-j));
                return;
            case 15:
                di9.A0(-j, f7cVar);
                return;
            default:
                return;
        }
    }
}
