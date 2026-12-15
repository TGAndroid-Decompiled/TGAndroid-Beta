package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class ph1 implements cnc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ph1(int i, long j, vy0 vy0Var, cyb cybVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = vy0Var;
        this.c = context;
        this.b = j;
        this.e = cybVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder V2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                vy0 vy0Var = (vy0) obj4;
                Context context = (Context) obj3;
                cyb cybVar = (cyb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        oj7.s1(i2).f3(X1, 0, true, new nh1(vy0Var, context, i2, j2, cybVar, (byte) 1));
                        return;
                    }
                    return;
                }
                vy0Var.dismiss();
                zh1.L0(context, i2, connectedbotstarref2, j2, cybVar);
                return;
            case 1:
                ij7 ij7Var = (ij7) obj5;
                Context context2 = (Context) obj3;
                cyb cybVar2 = (cyb) obj2;
                m41 m41Var = (m41) obj4;
                String str = (String) obj;
                if (str != null) {
                    g18.g(j);
                    ij7Var.run();
                    y18.v(context2, this.d, cybVar2, m41Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                dac dacVar = ((p9c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        m41 b0 = m41.b0(dacVar);
                        TLRPC.Chat M0 = dacVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            V2 = null;
                        } else if (arrayList.size() == 1) {
                            if (bf2.V(M0)) {
                                V2 = bm.V2(ki6.a0("HasBeenAddedToChannel", null, 2131749085, "**" + wlc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                V2 = bm.V2(ki6.a0("HasBeenAddedToGroup", null, 2131749084, "**" + wlc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (bf2.V(M0)) {
                            V2 = bm.V2(ki6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            V2 = bm.V2(ki6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, V2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = dacVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) dacVar).currentAccount;
                    dk.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public ph1(long j, ij7 ij7Var, Context context, int i, cyb cybVar, m41 m41Var) {
        this.b = j;
        this.f = ij7Var;
        this.c = context;
        this.d = i;
        this.e = cybVar;
        this.g = m41Var;
    }

    public ph1(p9c p9cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = p9cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
