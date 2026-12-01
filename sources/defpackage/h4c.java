package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class h4c extends d6 {
    public final Context a;
    public final w4c b;

    public h4c(w4c w4cVar, Context context) {
        this.b = w4cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        v3c v3cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        t4c t4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        w4c w4cVar = this.b;
        v3c v3cVar2 = w4cVar.s;
        ArrayList arrayList = w4cVar.b;
        HashSet hashSet = w4cVar.b0;
        long j = w4cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                w4cVar.C0();
                return;
            } else {
                w4cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                v3c v3cVar3 = w4cVar.getMessagesController().h4;
                v3cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = v3cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                v3cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new ru9(v3cVar3, (byte) 15));
                w4cVar.J = true;
                ov1 ov1Var = new ov1(sw6.k(j, "chat_id"));
                ov1Var.Ia = true;
                w4cVar.presentFragment(ov1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = w4cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = w4cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    gl6 gl6Var = new gl6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            gl6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) w4cVar).currentAccount;
                    f4c f4cVar = new f4c(this, this.a, i2, gl6Var, N0.id, w4cVar, j2);
                    f4cVar.b2 = new u02(this, j2, (byte) 12);
                    f4cVar.show();
                    return;
                }
                return;
            case 3:
                b3c e0 = b3c.e0(j, 0L);
                w4cVar.presentFragment(e0);
                gl.e3(new w2c(e0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    w4cVar.D0 = true;
                    w4cVar.O0 = true;
                    v3c v3cVar4 = w4cVar.s;
                    long j3 = w4cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        v3cVar = v3cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        v3cVar = v3cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    v3cVar.t(j3, i3, z, w4cVar);
                }
                w4cVar.C0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    w4cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), w4cVar.C0);
                }
                w4cVar.C0();
                return;
            case 7:
                w4cVar.D0(hashSet, new ixb(this, (byte) 4));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = v3cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        w4cVar.getMessagesController().w3(-j, f.id);
                        fg7 messagesController = w4cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        w4cVar.getMessagesStorage().f2(f.top_message, 0, w4cVar.a, f.id);
                    }
                }
                w4cVar.C0();
                return;
            case 9:
            case 10:
                w4cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v3cVar2.z(intValue2, j, z2);
                }
                w4cVar.C0();
                return;
            case 11:
                TLRPC.Chat M0 = w4cVar.getMessagesController().M0(Long.valueOf(j));
                ij.r(w4cVar, false, M0, null, false, true, false, false, new t1a(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < w4cVar.O.getChildCount()) {
                        View childAt = w4cVar.O.getChildAt(i9);
                        if ((childAt instanceof t4c) && (tL_forumTopic = (t4cVar = (t4c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        t4cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((o4c) arrayList.get(i5)).c != null && ((o4c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((o4c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (w4cVar.y <= 0) {
                        w4cVar.F = true;
                        w4cVar.E = (byte) 2;
                    }
                    w4cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (t4cVar != null) {
                        w4cVar.d1 = t4cVar;
                    }
                    int i10 = u4c.o3;
                    w4cVar.O.H1(!tL_forumTopic2.hidden, t4cVar);
                    w4cVar.Y0(true, true);
                    if (t4cVar != null) {
                        t4cVar.setTopicIcon(t4cVar.d5);
                    }
                }
                w4cVar.C0();
                return;
            case 14:
                if (ae2.N(w4cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    wo0 wo0Var = new wo0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = w4cVar.Y;
                    wo0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        wo0Var.getMessagesController().G0().b(wo0Var.S, wo0Var.U, new no0(wo0Var, (byte) 0));
                    }
                    w4cVar.presentFragment(wo0Var);
                    return;
                }
                w4cVar.getNotificationCenter().k(nr7.o3, Long.valueOf(-j));
                return;
            case 15:
                ig9.A0(-j, w4cVar);
                return;
            default:
                return;
        }
    }
}
