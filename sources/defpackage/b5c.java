package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class b5c extends d6 {
    public final Context a;
    public final q5c b;

    public b5c(q5c q5cVar, Context context) {
        this.b = q5cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        p4c p4cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        n5c n5cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        q5c q5cVar = this.b;
        p4c p4cVar2 = q5cVar.s;
        ArrayList arrayList = q5cVar.b;
        HashSet hashSet = q5cVar.b0;
        long j = q5cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                q5cVar.D0();
                return;
            } else {
                q5cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                p4c p4cVar3 = q5cVar.getMessagesController().h4;
                p4cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = p4cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                p4cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new hv9(p4cVar3, (byte) 15));
                q5cVar.J = true;
                bw1 bw1Var = new bw1(my6.k(j, "chat_id"));
                bw1Var.Ia = true;
                q5cVar.presentFragment(bw1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = q5cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = q5cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    zl6 zl6Var = new zl6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            zl6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) q5cVar).currentAccount;
                    z4c z4cVar = new z4c(this, this.a, i2, zl6Var, N0.id, q5cVar, j2);
                    z4cVar.b2 = new h12(this, j2, (byte) 12);
                    z4cVar.show();
                    return;
                }
                return;
            case 3:
                v3c f0 = v3c.f0(j, 0L);
                q5cVar.presentFragment(f0);
                ol.e3(new q3c(f0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    q5cVar.D0 = true;
                    q5cVar.O0 = true;
                    p4c p4cVar4 = q5cVar.s;
                    long j3 = q5cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        p4cVar = p4cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        p4cVar = p4cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    p4cVar.t(j3, i3, z, q5cVar);
                }
                q5cVar.D0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    q5cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), q5cVar.C0);
                }
                q5cVar.D0();
                return;
            case 7:
                q5cVar.E0(hashSet, new cyb(this, (byte) 4));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = p4cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        q5cVar.getMessagesController().v3(-j, f.id);
                        yg7 messagesController = q5cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.q3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        q5cVar.getMessagesStorage().f2(f.top_message, 0, q5cVar.a, f.id);
                    }
                }
                q5cVar.D0();
                return;
            case 9:
            case 10:
                q5cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    p4cVar2.z(intValue2, j, z2);
                }
                q5cVar.D0();
                return;
            case 11:
                TLRPC.Chat M0 = q5cVar.getMessagesController().M0(Long.valueOf(j));
                qj.r(q5cVar, false, M0, null, false, true, false, false, new j2a(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < q5cVar.O.getChildCount()) {
                        View childAt = q5cVar.O.getChildAt(i9);
                        if ((childAt instanceof n5c) && (tL_forumTopic = (n5cVar = (n5c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        n5cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((i5c) arrayList.get(i5)).c != null && ((i5c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((i5c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (q5cVar.y <= 0) {
                        q5cVar.F = true;
                        q5cVar.E = (byte) 2;
                    }
                    q5cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (n5cVar != null) {
                        q5cVar.d1 = n5cVar;
                    }
                    int i10 = o5c.o3;
                    q5cVar.O.I1(!tL_forumTopic2.hidden, n5cVar);
                    q5cVar.Z0(true, true);
                    if (n5cVar != null) {
                        n5cVar.setTopicIcon(n5cVar.d5);
                    }
                }
                q5cVar.D0();
                return;
            case 14:
                if (ne2.N(q5cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    ip0 ip0Var = new ip0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = q5cVar.Y;
                    ip0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        ip0Var.getMessagesController().G0().b(ip0Var.S, ip0Var.U, new zo0(ip0Var, (byte) 0));
                    }
                    q5cVar.presentFragment(ip0Var);
                    return;
                }
                q5cVar.getNotificationCenter().k(ds7.o3, Long.valueOf(-j));
                return;
            case 15:
                xg9.A0(-j, q5cVar);
                return;
            default:
                return;
        }
    }
}
