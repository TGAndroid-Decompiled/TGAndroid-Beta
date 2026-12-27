package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g3e extends d6 {
    public final Context a;
    public final u3e b;

    public g3e(u3e u3eVar, Context context) {
        this.b = u3eVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        u2e u2eVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        r3e r3eVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        u3e u3eVar = this.b;
        u2e u2eVar2 = u3eVar.s;
        ArrayList arrayList = u3eVar.b;
        HashSet hashSet = u3eVar.e0;
        long j = u3eVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                u3eVar.L0();
                return;
            } else {
                u3eVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                u2e u2eVar3 = u3eVar.getMessagesController().m4;
                u2eVar3.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = u2eVar3.getMessagesController().j1(j);
                tLMethod.enabled = true;
                u2eVar3.getConnectionsManager().sendRequest(tLMethod, new sja(u2eVar3, (byte) 14));
                u3eVar.M = true;
                rx1 rx1Var = new rx1(qz6.j(j, "chat_id"));
                rx1Var.Sa = true;
                u3eVar.presentFragment(rx1Var);
                return;
            case 2:
                TLRPC.ChatFull P0 = u3eVar.getMessagesController().P0(j);
                TLRPC.ChatFull chatFull = u3eVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    P0.participants = chatParticipants;
                }
                if (P0 != null) {
                    fv6 fv6Var = new fv6();
                    if (P0.participants != null) {
                        while (i5 < P0.participants.participants.size()) {
                            fv6Var.k(P0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) u3eVar).currentAccount;
                    e3e e3eVar = new e3e(this, this.a, i2, fv6Var, P0.id, u3eVar, j2);
                    e3eVar.e2 = new e32(this, j2, (byte) 15);
                    e3eVar.show();
                    return;
                }
                return;
            case 3:
                a2e n0 = a2e.n0(j, 0L);
                u3eVar.presentFragment(n0);
                an.i3(new u1e(n0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    u3eVar.G0 = true;
                    u3eVar.R0 = true;
                    u2e u2eVar4 = u3eVar.s;
                    long j3 = u3eVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        u2eVar = u2eVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        u2eVar = u2eVar4;
                        i3 = intValue;
                        z = false;
                    }
                    u2eVar.u(j3, i3, z, u3eVar);
                }
                u3eVar.L0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u3eVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), u3eVar.F0);
                }
                u3eVar.L0();
                return;
            case 7:
                u3eVar.M0(hashSet, new oub(this, (byte) 26));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic g = u2eVar2.g(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (g != null) {
                        u3eVar.getMessagesController().B3(-j, g.id);
                        kq7 messagesController = u3eVar.getMessagesController();
                        long j4 = -j;
                        int i7 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.w3(j4, i7, 0, i4, false, g.id, 0, true, 0);
                        u3eVar.getMessagesStorage().k2(g.top_message, 0, u3eVar.a, g.id);
                    }
                }
                u3eVar.L0();
                return;
            case 9:
            case 10:
                u3eVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u2eVar2.A(intValue2, j, z2);
                }
                u3eVar.L0();
                return;
            case 11:
                TLRPC.Chat O0 = u3eVar.getMessagesController().O0(Long.valueOf(j));
                dl.r(u3eVar, false, O0, null, false, true, false, false, new m6a(this, O0, (byte) 19));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < u3eVar.R.getChildCount()) {
                        View childAt = u3eVar.R.getChildAt(i9);
                        if ((childAt instanceof r3e) && (tL_forumTopic = (r3eVar = (r3e) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        r3eVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((n3e) arrayList.get(i5)).c != null && ((n3e) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((n3e) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (u3eVar.y <= 0) {
                        u3eVar.I = true;
                        u3eVar.H = (byte) 2;
                    }
                    u3eVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (r3eVar != null) {
                        u3eVar.g1 = r3eVar;
                    }
                    int i10 = s3e.r3;
                    u3eVar.R.K1(!tL_forumTopic2.hidden, r3eVar);
                    u3eVar.h1(true, true);
                    if (r3eVar != null) {
                        r3eVar.setTopicIcon(r3eVar.g5);
                    }
                }
                u3eVar.L0();
                return;
            case 14:
                if (yg2.N(u3eVar.getMessagesController().O0(Long.valueOf(j)))) {
                    fr0 fr0Var = new fr0(-j);
                    opc opcVar = u3eVar.b0;
                    fr0Var.X = opcVar;
                    if (opcVar != null) {
                        fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
                    }
                    u3eVar.presentFragment(fr0Var);
                    return;
                }
                u3eVar.getNotificationCenter().k(e38.t3, Long.valueOf(-j));
                return;
            case 15:
                zs9.B0(-j, u3eVar);
                return;
            default:
                return;
        }
    }
}
