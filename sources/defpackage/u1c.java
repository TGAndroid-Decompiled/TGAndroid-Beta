package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class u1c extends d6 {
    public final Context a;
    public final k2c b;

    public u1c(k2c k2cVar, Context context) {
        this.b = k2cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        h1c h1cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        g2c g2cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        k2c k2cVar = this.b;
        h1c h1cVar2 = k2cVar.s;
        ArrayList arrayList = k2cVar.b;
        HashSet hashSet = k2cVar.b0;
        long j = k2cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                k2cVar.C0();
                return;
            } else {
                k2cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                h1c h1cVar3 = k2cVar.getMessagesController().h4;
                h1cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = h1cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                h1cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new is9(h1cVar3, (byte) 15));
                k2cVar.J = true;
                cv1 cv1Var = new cv1(uv6.k(j, "chat_id"));
                cv1Var.Ha = true;
                k2cVar.presentFragment(cv1Var);
                return;
            case 2:
                TLRPC.ChatFull N0 = k2cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = k2cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    ej6 ej6Var = new ej6();
                    if (N0.participants != null) {
                        while (i5 < N0.participants.participants.size()) {
                            ej6Var.k(N0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) k2cVar).currentAccount;
                    s1c s1cVar = new s1c(this, this.a, i2, ej6Var, N0.id, k2cVar, j2);
                    s1cVar.f2 = new l02(this, j2, (byte) 12);
                    s1cVar.show();
                    return;
                }
                return;
            case 3:
                n0c d0 = n0c.d0(j, 0L);
                k2cVar.presentFragment(d0);
                gl.e3(new i0c(d0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    k2cVar.D0 = true;
                    k2cVar.O0 = true;
                    h1c h1cVar4 = k2cVar.s;
                    long j3 = k2cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        h1cVar = h1cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        h1cVar = h1cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    h1cVar.t(j3, i3, z, k2cVar);
                }
                k2cVar.C0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    k2cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), k2cVar.C0);
                }
                k2cVar.C0();
                return;
            case 7:
                k2cVar.D0(hashSet, new l1c(this, (byte) 1));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = h1cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        k2cVar.getMessagesController().w3(-j, f.id);
                        ce7 messagesController = k2cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.r3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        k2cVar.getMessagesStorage().f2(f.top_message, 0, k2cVar.a, f.id);
                    }
                }
                k2cVar.C0();
                return;
            case 9:
            case 10:
                k2cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h1cVar2.z(intValue2, j, z2);
                }
                k2cVar.C0();
                return;
            case 11:
                TLRPC.Chat M0 = k2cVar.getMessagesController().M0(Long.valueOf(j));
                ij.r(k2cVar, false, M0, null, false, true, false, false, new kz9(this, M0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < k2cVar.O.getChildCount()) {
                        View childAt = k2cVar.O.getChildAt(i9);
                        if ((childAt instanceof g2c) && (tL_forumTopic = (g2cVar = (g2c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        g2cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((b2c) arrayList.get(i5)).c != null && ((b2c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((b2c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (k2cVar.y <= 0) {
                        k2cVar.F = true;
                        k2cVar.E = (byte) 2;
                    }
                    k2cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (g2cVar != null) {
                        k2cVar.d1 = g2cVar;
                    }
                    int i10 = i2c.o3;
                    k2cVar.O.E1(!tL_forumTopic2.hidden, g2cVar);
                    k2cVar.Y0(true, true);
                    if (g2cVar != null) {
                        g2cVar.setTopicIcon(g2cVar.d5);
                    }
                }
                k2cVar.C0();
                return;
            case 14:
                if (fd2.N(k2cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    lo0 lo0Var = new lo0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = k2cVar.Y;
                    lo0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        lo0Var.getMessagesController().G0().b(lo0Var.S, lo0Var.U, new co0(lo0Var, (byte) 0));
                    }
                    k2cVar.presentFragment(lo0Var);
                    return;
                }
                k2cVar.getNotificationCenter().k(ep7.p3, Long.valueOf(-j));
                return;
            case 15:
                xd9.G0(-j, k2cVar);
                return;
            default:
                return;
        }
    }
}
