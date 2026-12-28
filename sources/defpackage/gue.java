package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gue extends c6 {
    public final Context a;
    public final uue b;

    public gue(uue uueVar, Context context) {
        this.b = uueVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        lwb lwbVar;
        tte tteVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        rue rueVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        uue uueVar = this.b;
        tte tteVar2 = uueVar.s;
        ArrayList arrayList = uueVar.b;
        HashSet hashSet = uueVar.e0;
        long j = uueVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                uueVar.L0();
                return;
            } else {
                uueVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                tte tteVar3 = uueVar.getMessagesController().m4;
                tteVar3.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = tteVar3.getMessagesController().j1(j);
                tLMethod.enabled = true;
                tteVar3.getConnectionsManager().sendRequest(tLMethod, new kpa(tteVar3, (byte) 13));
                uueVar.M = true;
                yv1 yv1Var = new yv1(ss6.k(j, "chat_id"));
                yv1Var.Sa = true;
                uueVar.presentFragment(yv1Var);
                return;
            case 2:
                vub P0 = uueVar.getMessagesController().P0(j);
                vub vubVar = uueVar.N;
                if (vubVar != null && (lwbVar = vubVar.participants) != null) {
                    P0.participants = lwbVar;
                }
                if (P0 != null) {
                    xo6 xo6Var = new xo6();
                    if (P0.participants != null) {
                        while (i5 < P0.participants.participants.size()) {
                            xo6Var.k(P0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) uueVar).currentAccount;
                    eue eueVar = new eue(this, this.a, i2, xo6Var, P0.id, uueVar, j2);
                    eueVar.e2 = new j12(this, j2, (byte) 14);
                    eueVar.show();
                    return;
                }
                return;
            case 3:
                zse n0 = zse.n0(j, 0L);
                uueVar.presentFragment(n0);
                nm.i3(new use(n0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    uueVar.G0 = true;
                    uueVar.R0 = true;
                    tte tteVar4 = uueVar.s;
                    long j3 = uueVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        tteVar = tteVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        tteVar = tteVar4;
                        i3 = intValue;
                        z = false;
                    }
                    tteVar.u(j3, i3, z, uueVar);
                }
                uueVar.L0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    uueVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), uueVar.F0);
                }
                uueVar.L0();
                return;
            case 7:
                uueVar.M0(hashSet, new ghb(this, (byte) 29));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic g = tteVar2.g(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (g != null) {
                        uueVar.getMessagesController().B3(-j, g.id);
                        gj7 messagesController = uueVar.getMessagesController();
                        long j4 = -j;
                        int i7 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.w3(j4, i7, 0, i4, false, g.id, 0, true, 0);
                        uueVar.getMessagesStorage().k2(g.top_message, 0, uueVar.a, g.id);
                    }
                }
                uueVar.L0();
                return;
            case 9:
            case 10:
                uueVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tteVar2.A(intValue2, j, z2);
                }
                uueVar.L0();
                return;
            case 11:
                tub O0 = uueVar.getMessagesController().O0(Long.valueOf(j));
                qk.r(uueVar, false, O0, null, false, true, false, false, new dx9(this, O0, (byte) 19));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < uueVar.R.getChildCount()) {
                        View childAt = uueVar.R.getChildAt(i9);
                        if ((childAt instanceof rue) && (tL_forumTopic = (rueVar = (rue) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        rueVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((nue) arrayList.get(i5)).c != null && ((nue) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((nue) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (uueVar.y <= 0) {
                        uueVar.I = true;
                        uueVar.H = (byte) 2;
                    }
                    uueVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (rueVar != null) {
                        uueVar.g1 = rueVar;
                    }
                    int i10 = sue.r3;
                    uueVar.R.K1(!tL_forumTopic2.hidden, rueVar);
                    uueVar.h1(true, true);
                    if (rueVar != null) {
                        rueVar.setTopicIcon(rueVar.g5);
                    }
                }
                uueVar.L0();
                return;
            case 14:
                if (pe2.N(uueVar.getMessagesController().O0(Long.valueOf(j)))) {
                    hq0 hq0Var = new hq0(-j);
                    ahd ahdVar = uueVar.b0;
                    hq0Var.X = ahdVar;
                    if (ahdVar != null) {
                        hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
                    }
                    uueVar.presentFragment(hq0Var);
                    return;
                }
                uueVar.getNotificationCenter().k(yv7.t3, Long.valueOf(-j));
                return;
            case 15:
                uj9.B0(-j, uueVar);
                return;
            default:
                return;
        }
    }
}
