package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class ji1 implements yvc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ji1(int i, long j, jz0 jz0Var, f6c f6cVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = jz0Var;
        this.c = context;
        this.b = j;
        this.e = f6cVar;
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
                jz0 jz0Var = (jz0) obj4;
                Context context = (Context) obj3;
                f6c f6cVar = (f6c) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ep7.s1(i2).f3(X1, 0, true, new hi1(jz0Var, context, i2, j2, f6cVar, (byte) 1));
                        return;
                    }
                    return;
                }
                jz0Var.dismiss();
                ti1.S0(context, i2, connectedbotstarref2, j2, f6cVar);
                return;
            case 1:
                ln7 ln7Var = (ln7) obj5;
                Context context2 = (Context) obj3;
                f6c f6cVar2 = (f6c) obj2;
                d51 d51Var = (d51) obj4;
                String str = (String) obj;
                if (str != null) {
                    r78.g(j);
                    ln7Var.run();
                    j88.v(context2, this.d, f6cVar2, d51Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                lic licVar = ((xhc) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        d51 b0 = d51.b0(licVar);
                        TLRPC.Chat M0 = licVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            V2 = null;
                        } else if (arrayList.size() == 1) {
                            if (dg2.V(M0)) {
                                V2 = cm.V2(on6.a0("HasBeenAddedToChannel", null, 2131749049, "**" + muc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                V2 = cm.V2(on6.a0("HasBeenAddedToGroup", null, 2131749048, "**" + muc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (dg2.V(M0)) {
                            V2 = cm.V2(on6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            V2 = cm.V2(on6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, V2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = licVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) licVar).currentAccount;
                    ek.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public ji1(long j, ln7 ln7Var, Context context, int i, f6c f6cVar, d51 d51Var) {
        this.b = j;
        this.f = ln7Var;
        this.c = context;
        this.d = i;
        this.e = f6cVar;
        this.g = d51Var;
    }

    public ji1(xhc xhcVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = xhcVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
