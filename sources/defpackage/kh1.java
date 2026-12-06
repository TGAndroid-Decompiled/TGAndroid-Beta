package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class kh1 implements mkc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public kh1(int i, long j, qy0 qy0Var, nvb nvbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = qy0Var;
        this.c = context;
        this.b = j;
        this.e = nvbVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder U2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                qy0 qy0Var = (qy0) obj4;
                Context context = (Context) obj3;
                nvb nvbVar = (nvb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        qh7.s1(i2).f3(X1, 0, true, new ih1(qy0Var, context, i2, j2, nvbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                qy0Var.dismiss();
                uh1.K0(context, i2, connectedbotstarref2, j2, nvbVar);
                return;
            case 1:
                ci7 ci7Var = (ci7) obj5;
                Context context2 = (Context) obj3;
                nvb nvbVar2 = (nvb) obj2;
                h41 h41Var = (h41) obj4;
                String str = (String) obj;
                if (str != null) {
                    jz7.g(j);
                    ci7Var.run();
                    wz7.u(context2, this.d, nvbVar2, h41Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                l7c l7cVar = ((x6c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        h41 b0 = h41.b0(l7cVar);
                        TLRPC.Chat M0 = l7cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            U2 = null;
                        } else if (arrayList.size() == 1) {
                            if (se2.V(M0)) {
                                U2 = ul.U2(fg6.a0("HasBeenAddedToChannel", null, 2131749111, "**" + ijc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                U2 = ul.U2(fg6.a0("HasBeenAddedToGroup", null, 2131749110, "**" + ijc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (se2.V(M0)) {
                            U2 = ul.U2(fg6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            U2 = ul.U2(fg6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, U2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = l7cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) l7cVar).currentAccount;
                    xj.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public kh1(long j, ci7 ci7Var, Context context, int i, nvb nvbVar, h41 h41Var) {
        this.b = j;
        this.f = ci7Var;
        this.c = context;
        this.d = i;
        this.e = nvbVar;
        this.g = h41Var;
    }

    public kh1(x6c x6cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = x6cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
