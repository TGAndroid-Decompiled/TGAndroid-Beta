package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class fg1 implements gfc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fg1(int i, long j, nx0 nx0Var, kqb kqbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = nx0Var;
        this.c = context;
        this.b = j;
        this.e = kqbVar;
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
                nx0 nx0Var = (nx0) obj4;
                Context context = (Context) obj3;
                kqb kqbVar = (kqb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ce7.s1(i2).f3(X1, 0, true, new dg1(nx0Var, context, i2, j2, kqbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                nx0Var.dismiss();
                pg1.J0(context, i2, connectedbotstarref2, j2, kqbVar);
                return;
            case 1:
                oe7 oe7Var = (oe7) obj5;
                Context context2 = (Context) obj3;
                kqb kqbVar2 = (kqb) obj2;
                e31 e31Var = (e31) obj4;
                String str = (String) obj;
                if (str != null) {
                    qu7.g(j);
                    oe7Var.run();
                    ev7.t(context2, this.d, kqbVar2, e31Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                k2c k2cVar = ((u1c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        e31 b0 = e31.b0(k2cVar);
                        TLRPC.Chat M0 = k2cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() == 1) {
                            if (fd2.V(M0)) {
                                T2 = gl.T2(sc6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + cec.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                T2 = gl.T2(sc6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + cec.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (fd2.V(M0)) {
                            T2 = gl.T2(sc6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            T2 = gl.T2(sc6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = k2cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) k2cVar).currentAccount;
                    ij.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public fg1(long j, oe7 oe7Var, Context context, int i, kqb kqbVar, e31 e31Var) {
        this.b = j;
        this.f = oe7Var;
        this.c = context;
        this.d = i;
        this.e = kqbVar;
        this.g = e31Var;
    }

    public fg1(u1c u1cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = u1cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
