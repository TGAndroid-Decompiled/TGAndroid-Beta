package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class ph1 implements zmc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ph1(int i, long j, vy0 vy0Var, ayb aybVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = vy0Var;
        this.c = context;
        this.b = j;
        this.e = aybVar;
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
                ayb aybVar = (ayb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        mj7.s1(i2).f3(X1, 0, true, new nh1(vy0Var, context, i2, j2, aybVar, (byte) 1));
                        return;
                    }
                    return;
                }
                vy0Var.dismiss();
                zh1.L0(context, i2, connectedbotstarref2, j2, aybVar);
                return;
            case 1:
                gj7 gj7Var = (gj7) obj5;
                Context context2 = (Context) obj3;
                ayb aybVar2 = (ayb) obj2;
                m41 m41Var = (m41) obj4;
                String str = (String) obj;
                if (str != null) {
                    e18.g(j);
                    gj7Var.run();
                    w18.v(context2, this.d, aybVar2, m41Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                bac bacVar = ((n9c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        m41 b0 = m41.b0(bacVar);
                        TLRPC.Chat M0 = bacVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            V2 = null;
                        } else if (arrayList.size() == 1) {
                            if (bf2.V(M0)) {
                                V2 = bm.V2(ii6.a0("HasBeenAddedToChannel", null, 2131749085, "**" + tlc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                V2 = bm.V2(ii6.a0("HasBeenAddedToGroup", null, 2131749084, "**" + tlc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (bf2.V(M0)) {
                            V2 = bm.V2(ii6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            V2 = bm.V2(ii6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, V2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = bacVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) bacVar).currentAccount;
                    dk.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public ph1(long j, gj7 gj7Var, Context context, int i, ayb aybVar, m41 m41Var) {
        this.b = j;
        this.f = gj7Var;
        this.c = context;
        this.d = i;
        this.e = aybVar;
        this.g = m41Var;
    }

    public ph1(n9c n9cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = n9cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
