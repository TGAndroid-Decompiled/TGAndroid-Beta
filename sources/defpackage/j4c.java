package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class j4c extends d6 {
    public final Context a;
    public final y4c b;

    public j4c(y4c y4cVar, Context context) {
        this.b = y4cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        x3c x3cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        v4c v4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        y4c y4cVar = this.b;
        x3c x3cVar2 = y4cVar.s;
        ArrayList arrayList = y4cVar.b;
        HashSet hashSet = y4cVar.b0;
        long j = y4cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                y4cVar.D0();
                return;
            } else {
                y4cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                x3c x3cVar3 = y4cVar.getMessagesController().h4;
                x3cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = x3cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                x3cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new su9(x3cVar3, (byte) 15));
                y4cVar.J = true;
                ov1 ov1Var = new ov1(rw6.k(j, "chat_id"));
                ov1Var.Ia = true;
                y4cVar.presentFragment(ov1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = y4cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = y4cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    fl6 fl6Var = new fl6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            fl6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) y4cVar).currentAccount;
                    h4c h4cVar = new h4c(this, this.a, i2, fl6Var, N0.id, y4cVar, j2);
                    h4cVar.b2 = new u02(this, j2, (byte) 12);
                    h4cVar.show();
                    return;
                }
                return;
            case 3:
                d3c f0 = d3c.f0(j, 0L);
                y4cVar.presentFragment(f0);
                gl.e3(new y2c(f0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    y4cVar.D0 = true;
                    y4cVar.O0 = true;
                    x3c x3cVar4 = y4cVar.s;
                    long j3 = y4cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        x3cVar = x3cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        x3cVar = x3cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    x3cVar.t(j3, i3, z, y4cVar);
                }
                y4cVar.D0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    y4cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), y4cVar.C0);
                }
                y4cVar.D0();
                return;
            case 7:
                y4cVar.E0(hashSet, new hxb(this, (byte) 6));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = x3cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        y4cVar.getMessagesController().w3(-j, f.id);
                        fg7 messagesController = y4cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        y4cVar.getMessagesStorage().f2(f.top_message, 0, y4cVar.a, f.id);
                    }
                }
                y4cVar.D0();
                return;
            case 9:
            case 10:
                y4cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x3cVar2.z(intValue2, j, z2);
                }
                y4cVar.D0();
                return;
            case 11:
                TLRPC.Chat M0 = y4cVar.getMessagesController().M0(Long.valueOf(j));
                ij.r(y4cVar, false, M0, null, false, true, false, false, new u1a(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < y4cVar.O.getChildCount()) {
                        View childAt = y4cVar.O.getChildAt(i9);
                        if ((childAt instanceof v4c) && (tL_forumTopic = (v4cVar = (v4c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        v4cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((q4c) arrayList.get(i5)).c != null && ((q4c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((q4c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (y4cVar.y <= 0) {
                        y4cVar.F = true;
                        y4cVar.E = (byte) 2;
                    }
                    y4cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (v4cVar != null) {
                        y4cVar.d1 = v4cVar;
                    }
                    int i10 = w4c.o3;
                    y4cVar.O.H1(!tL_forumTopic2.hidden, v4cVar);
                    y4cVar.Z0(true, true);
                    if (v4cVar != null) {
                        v4cVar.setTopicIcon(v4cVar.d5);
                    }
                }
                y4cVar.D0();
                return;
            case 14:
                if (ae2.N(y4cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    wo0 wo0Var = new wo0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = y4cVar.Y;
                    wo0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        wo0Var.getMessagesController().G0().b(wo0Var.S, wo0Var.U, new no0(wo0Var, (byte) 0));
                    }
                    y4cVar.presentFragment(wo0Var);
                    return;
                }
                y4cVar.getNotificationCenter().k(or7.o3, Long.valueOf(-j));
                return;
            case 15:
                ig9.A0(-j, y4cVar);
                return;
            default:
                return;
        }
    }
}
