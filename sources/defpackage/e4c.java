package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class e4c extends d6 {
    public final Context a;
    public final t4c b;

    public e4c(t4c t4cVar, Context context) {
        this.b = t4cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        s3c s3cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        q4c q4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        t4c t4cVar = this.b;
        s3c s3cVar2 = t4cVar.s;
        ArrayList arrayList = t4cVar.b;
        HashSet hashSet = t4cVar.b0;
        long j = t4cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                t4cVar.C0();
                return;
            } else {
                t4cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                s3c s3cVar3 = t4cVar.getMessagesController().h4;
                s3cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = s3cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                s3cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new ou9(s3cVar3, (byte) 15));
                t4cVar.J = true;
                ov1 ov1Var = new ov1(rw6.k(j, "chat_id"));
                ov1Var.Ia = true;
                t4cVar.presentFragment(ov1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = t4cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = t4cVar.K;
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
                    i2 = ((e) t4cVar).currentAccount;
                    c4c c4cVar = new c4c(this, this.a, i2, fl6Var, N0.id, t4cVar, j2);
                    c4cVar.b2 = new u02(this, j2, (byte) 12);
                    c4cVar.show();
                    return;
                }
                return;
            case 3:
                y2c e0 = y2c.e0(j, 0L);
                t4cVar.presentFragment(e0);
                gl.e3(new t2c(e0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    t4cVar.D0 = true;
                    t4cVar.O0 = true;
                    s3c s3cVar4 = t4cVar.s;
                    long j3 = t4cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        s3cVar = s3cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        s3cVar = s3cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    s3cVar.t(j3, i3, z, t4cVar);
                }
                t4cVar.C0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t4cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), t4cVar.C0);
                }
                t4cVar.C0();
                return;
            case 7:
                t4cVar.D0(hashSet, new cxb(this, (byte) 6));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = s3cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        t4cVar.getMessagesController().w3(-j, f.id);
                        fg7 messagesController = t4cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        t4cVar.getMessagesStorage().f2(f.top_message, 0, t4cVar.a, f.id);
                    }
                }
                t4cVar.C0();
                return;
            case 9:
            case 10:
                t4cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s3cVar2.z(intValue2, j, z2);
                }
                t4cVar.C0();
                return;
            case 11:
                TLRPC.Chat M0 = t4cVar.getMessagesController().M0(Long.valueOf(j));
                ij.r(t4cVar, false, M0, null, false, true, false, false, new q1a(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < t4cVar.O.getChildCount()) {
                        View childAt = t4cVar.O.getChildAt(i9);
                        if ((childAt instanceof q4c) && (tL_forumTopic = (q4cVar = (q4c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        q4cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((l4c) arrayList.get(i5)).c != null && ((l4c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((l4c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (t4cVar.y <= 0) {
                        t4cVar.F = true;
                        t4cVar.E = (byte) 2;
                    }
                    t4cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (q4cVar != null) {
                        t4cVar.d1 = q4cVar;
                    }
                    int i10 = r4c.o3;
                    t4cVar.O.H1(!tL_forumTopic2.hidden, q4cVar);
                    t4cVar.Y0(true, true);
                    if (q4cVar != null) {
                        q4cVar.setTopicIcon(q4cVar.d5);
                    }
                }
                t4cVar.C0();
                return;
            case 14:
                if (ae2.N(t4cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    wo0 wo0Var = new wo0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = t4cVar.Y;
                    wo0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        wo0Var.getMessagesController().G0().b(wo0Var.S, wo0Var.U, new no0(wo0Var, (byte) 0));
                    }
                    t4cVar.presentFragment(wo0Var);
                    return;
                }
                t4cVar.getNotificationCenter().k(kr7.o3, Long.valueOf(-j));
                return;
            case 15:
                fg9.A0(-j, t4cVar);
                return;
            default:
                return;
        }
    }
}
