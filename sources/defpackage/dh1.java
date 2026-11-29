package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class dh1 implements rfc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public dh1(int i, long j, my0 my0Var, wqb wqbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = my0Var;
        this.c = context;
        this.b = j;
        this.e = wqbVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder S2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                my0 my0Var = (my0) obj4;
                Context context = (Context) obj3;
                wqb wqbVar = (wqb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(connectedbotstarref.bot_id));
                    if (Y1 != null) {
                        ye7.t1(i2).g3(Y1, 0, true, new bh1(my0Var, context, i2, j2, wqbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                my0Var.dismiss();
                nh1.K0(context, i2, connectedbotstarref2, j2, wqbVar);
                return;
            case 1:
                kf7 kf7Var = (kf7) obj5;
                Context context2 = (Context) obj3;
                wqb wqbVar2 = (wqb) obj2;
                d41 d41Var = (d41) obj4;
                String str = (String) obj;
                if (str != null) {
                    av7.g(j);
                    kf7Var.run();
                    nv7.t(context2, this.d, wqbVar2, d41Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                u2c u2cVar = ((f2c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        d41 b0 = d41.b0(u2cVar);
                        TLRPC.Chat N0 = u2cVar.getMessagesController().N0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            S2 = null;
                        } else if (arrayList.size() == 1) {
                            if (de2.V(N0)) {
                                S2 = hm.S2(nd6.a0("HasBeenAddedToChannel", null, 2131749086, "**" + nec.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                S2 = hm.S2(nd6.a0("HasBeenAddedToGroup", null, 2131749085, "**" + nec.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (de2.V(N0)) {
                            S2 = hm.S2(nd6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            S2 = hm.S2(nd6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, S2, null, null).j();
                        return;
                    }
                    TLRPC.Chat N02 = u2cVar.getMessagesController().N0(Long.valueOf(j));
                    i = ((e) u2cVar).currentAccount;
                    jk.f(i, N02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public dh1(long j, kf7 kf7Var, Context context, int i, wqb wqbVar, d41 d41Var) {
        this.b = j;
        this.f = kf7Var;
        this.c = context;
        this.d = i;
        this.e = wqbVar;
        this.g = d41Var;
    }

    public dh1(f2c f2cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = f2cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
