package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jxe extends c6 {
    public final Context a;
    public final xxe b;

    public jxe(xxe xxeVar, Context context) {
        this.b = xxeVar;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        tyb tybVar;
        wwe wweVar;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        uxe uxeVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        xxe xxeVar = this.b;
        wwe wweVar2 = xxeVar.s;
        ArrayList arrayList = xxeVar.b;
        HashSet hashSet = xxeVar.e0;
        long j = xxeVar.a;
        if (i == -1) {
            if (hashSet.size() > 0) {
                xxeVar.L0();
                return;
            } else {
                xxeVar.finishFragment();
                return;
            }
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i5 = 0;
        switch (i) {
            case 1:
                wwe wweVar3 = xxeVar.getMessagesController().m4;
                wweVar3.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = wweVar3.getMessagesController().j1(j);
                tLMethod.enabled = true;
                wweVar3.getConnectionsManager().sendRequest(tLMethod, new dra(wweVar3, (byte) 13));
                xxeVar.M = true;
                yv1 yv1Var = new yv1(zt6.k(j, "chat_id"));
                yv1Var.Sa = true;
                xxeVar.presentFragment(yv1Var);
                return;
            case 2:
                dxb P0 = xxeVar.getMessagesController().P0(j);
                dxb dxbVar = xxeVar.N;
                if (dxbVar != null && (tybVar = dxbVar.participants) != null) {
                    P0.participants = tybVar;
                }
                if (P0 != null) {
                    sp6 sp6Var = new sp6();
                    if (P0.participants != null) {
                        while (i5 < P0.participants.participants.size()) {
                            sp6Var.k(P0.participants.participants.get(i5).user_id, null);
                            i5++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) xxeVar).currentAccount;
                    hxe hxeVar = new hxe(this, this.a, i2, sp6Var, P0.id, xxeVar, j2);
                    hxeVar.e2 = new k12(this, j2, (byte) 15);
                    hxeVar.show();
                    return;
                }
                return;
            case 3:
                cwe n0 = cwe.n0(j, 0L);
                xxeVar.presentFragment(n0);
                nm.i3(new wve(n0, (byte) 1), 200L);
                return;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    xxeVar.G0 = true;
                    xxeVar.R0 = true;
                    wwe wweVar4 = xxeVar.s;
                    long j3 = xxeVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        wweVar = wweVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        wweVar = wweVar4;
                        i3 = intValue;
                        z = false;
                    }
                    wweVar.u(j3, i3, z, xxeVar);
                }
                xxeVar.L0();
                return;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    xxeVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), xxeVar.F0);
                }
                xxeVar.L0();
                return;
            case 7:
                xxeVar.M0(hashSet, new axe(this, (byte) 1));
                return;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    TLRPC.TL_forumTopic g = wweVar2.g(j, ((Integer) arrayList2.get(i6)).intValue());
                    if (g != null) {
                        xxeVar.getMessagesController().z3(-j, g.id);
                        mk7 messagesController = xxeVar.getMessagesController();
                        long j4 = -j;
                        int i7 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        if (message != null) {
                            i4 = message.date;
                        } else {
                            i4 = 0;
                        }
                        messagesController.u3(j4, i7, 0, i4, false, g.id, 0, true, 0);
                        xxeVar.getMessagesStorage().l2(g.top_message, 0, xxeVar.a, g.id);
                    }
                }
                xxeVar.L0();
                return;
            case 9:
            case 10:
                xxeVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    int intValue2 = ((Integer) arrayList3.get(i8)).intValue();
                    if (i == 9) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wweVar2.A(intValue2, j, z2);
                }
                xxeVar.L0();
                return;
            case 11:
                bxb O0 = xxeVar.getMessagesController().O0(Long.valueOf(j));
                qk.r(xxeVar, false, O0, null, false, true, false, false, new hv9(this, O0, (byte) 20));
                return;
            case 12:
            case 13:
                int i9 = 0;
                while (true) {
                    if (i9 < xxeVar.R.getChildCount()) {
                        View childAt = xxeVar.R.getChildAt(i9);
                        if ((childAt instanceof uxe) && (tL_forumTopic = (uxeVar = (uxe) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i9++;
                        }
                    } else {
                        uxeVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i5 < arrayList.size()) {
                            if (arrayList.get(i5) != null && ((qxe) arrayList.get(i5)).c != null && ((qxe) arrayList.get(i5)).c.id == 1) {
                                tL_forumTopic2 = ((qxe) arrayList.get(i5)).c;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (xxeVar.y <= 0) {
                        xxeVar.I = true;
                        xxeVar.H = (byte) 2;
                    }
                    xxeVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (uxeVar != null) {
                        xxeVar.g1 = uxeVar;
                    }
                    int i10 = vxe.r3;
                    xxeVar.R.K1(!tL_forumTopic2.hidden, uxeVar);
                    xxeVar.h1(true, true);
                    if (uxeVar != null) {
                        uxeVar.setTopicIcon(uxeVar.g5);
                    }
                }
                xxeVar.L0();
                return;
            case 14:
                if (qe2.N(xxeVar.getMessagesController().O0(Long.valueOf(j)))) {
                    hq0 hq0Var = new hq0(-j);
                    ujd ujdVar = xxeVar.b0;
                    hq0Var.X = ujdVar;
                    if (ujdVar != null) {
                        hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
                    }
                    xxeVar.presentFragment(hq0Var);
                    return;
                }
                xxeVar.getNotificationCenter().k(ex7.t3, Long.valueOf(-j));
                return;
            case 15:
                ml9.B0(-j, xxeVar);
                return;
            default:
                return;
        }
    }
}
