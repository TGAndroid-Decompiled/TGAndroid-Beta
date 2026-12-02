package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class eh1 implements qic {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public eh1(int i, long j, ky0 ky0Var, stb stbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = ky0Var;
        this.c = context;
        this.b = j;
        this.e = stbVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder T2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                ky0 ky0Var = (ky0) obj4;
                Context context = (Context) obj3;
                stb stbVar = (stb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        zg7.s1(i2).e3(X1, 0, true, new ch1(ky0Var, context, i2, j2, stbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                ky0Var.dismiss();
                oh1.K0(context, i2, connectedbotstarref2, j2, stbVar);
                return;
            case 1:
                uh7 uh7Var = (uh7) obj5;
                Context context2 = (Context) obj3;
                stb stbVar2 = (stb) obj2;
                b41 b41Var = (b41) obj4;
                String str = (String) obj;
                if (str != null) {
                    tx7.g(j);
                    uh7Var.run();
                    gy7.t(context2, this.d, stbVar2, b41Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                r5c r5cVar = ((c5c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        b41 b0 = b41.b0(r5cVar);
                        TLRPC.Chat M0 = r5cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() == 1) {
                            if (ne2.V(M0)) {
                                T2 = ol.T2(pf6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + mhc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                T2 = ol.T2(pf6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + mhc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (ne2.V(M0)) {
                            T2 = ol.T2(pf6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            T2 = ol.T2(pf6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = r5cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) r5cVar).currentAccount;
                    qj.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public eh1(long j, uh7 uh7Var, Context context, int i, stb stbVar, b41 b41Var) {
        this.b = j;
        this.f = uh7Var;
        this.c = context;
        this.d = i;
        this.e = stbVar;
        this.g = b41Var;
    }

    public eh1(c5c c5cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = c5cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
