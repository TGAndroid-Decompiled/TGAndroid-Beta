package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class f2c extends d6 {
    public final Context a;
    public final u2c b;

    public f2c(u2c u2cVar, Context context) {
        this.b = u2cVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        s1c s1cVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        r2c r2cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        u2c u2cVar = this.b;
        s1c s1cVar2 = u2cVar.s;
        ArrayList arrayList = u2cVar.b;
        HashSet hashSet = u2cVar.b0;
        long j = u2cVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                u2cVar.D0();
                return;
            } else {
                u2cVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                s1c s1cVar3 = u2cVar.getMessagesController().h4;
                s1cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = s1cVar3.getMessagesController().i1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                s1cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new qs9(s1cVar3, (byte) 15));
                u2cVar.J = true;
                zv1 zv1Var = new zv1(ow6.k(j, "chat_id"));
                zv1Var.Ha = true;
                u2cVar.presentFragment(zv1Var);
                return;
            case 2:
                TLRPC.ChatFull O0 = u2cVar.getMessagesController().O0(j);
                TLRPC.ChatFull chatFull = u2cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    O0.participants = chatParticipants;
                }
                if (O0 != null) {
                    zj6 zj6Var = new zj6();
                    if (O0.participants != null) {
                        while (i5 < O0.participants.participants.size()) {
                            zj6Var.k(O0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = O0.id;
                    i2 = ((e) u2cVar).currentAccount;
                    d2c d2cVar = new d2c(this, this.a, i2, zj6Var, O0.id, u2cVar, j2);
                    d2cVar.f2 = new h12(this, j2, (byte) 12);
                    d2cVar.show();
                    return;
                }
                return;
            case 3:
                y0c f0 = y0c.f0(j, 0L);
                u2cVar.presentFragment(f0);
                hm.d3(new t0c(f0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    u2cVar.D0 = true;
                    u2cVar.O0 = true;
                    s1c s1cVar4 = u2cVar.s;
                    long j3 = u2cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        s1cVar = s1cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        s1cVar = s1cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    s1cVar.t(j3, i3, z, u2cVar);
                }
                u2cVar.D0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u2cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), u2cVar.C0);
                }
                u2cVar.D0();
                return;
            case 7:
                u2cVar.E0(hashSet, new l0c(this, (byte) 3));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic f = s1cVar2.f(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (f != null) {
                        u2cVar.getMessagesController().x3(-j, f.id);
                        ye7 messagesController = u2cVar.getMessagesController();
                        long j4 = -j;
                        int i7 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.s3(j4, i7, 0, i4, false, f.id, 0, true, 0);
                        u2cVar.getMessagesStorage().f2(f.top_message, 0, u2cVar.a, f.id);
                    }
                }
                u2cVar.D0();
                return;
            case 9:
            case 10:
                u2cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s1cVar2.z(intValue2, j, z2);
                }
                u2cVar.D0();
                return;
            case 11:
                TLRPC.Chat N0 = u2cVar.getMessagesController().N0(Long.valueOf(j));
                jk.r(u2cVar, false, N0, null, false, true, false, false, new sz9(this, N0, (byte) 14));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < u2cVar.O.getChildCount()) {
                        View childAt = u2cVar.O.getChildAt(i9);
                        if ((childAt instanceof r2c) && (tL_forumTopic = (r2cVar = (r2c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        r2cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((m2c) arrayList.get(i5)).c != null && ((m2c) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((m2c) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (u2cVar.y <= 0) {
                        u2cVar.F = true;
                        u2cVar.E = (byte) 2;
                    }
                    u2cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (r2cVar != null) {
                        u2cVar.d1 = r2cVar;
                    }
                    int i10 = s2c.o3;
                    u2cVar.O.D1(!tL_forumTopic2.hidden, r2cVar);
                    u2cVar.Z0(true, true);
                    if (r2cVar != null) {
                        r2cVar.setTopicIcon(r2cVar.d5);
                    }
                }
                u2cVar.D0();
                return;
            case 14:
                if (de2.N(u2cVar.getMessagesController().N0(Long.valueOf(j)))) {
                    lp0 lp0Var = new lp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = u2cVar.Y;
                    lp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        lp0Var.getMessagesController().H0().b(lp0Var.S, lp0Var.U, new cp0(lp0Var, (byte) 0));
                    }
                    u2cVar.presentFragment(lp0Var);
                    return;
                }
                u2cVar.getNotificationCenter().k(op7.o3, Long.valueOf(-j));
                return;
            case 15:
                he9.G0(-j, u2cVar);
                return;
            default:
                return;
        }
    }
}
