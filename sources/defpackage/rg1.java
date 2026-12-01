package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class rg1 implements vhc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public rg1(int i, long j, yx0 yx0Var, atb atbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = yx0Var;
        this.c = context;
        this.b = j;
        this.e = atbVar;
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
                yx0 yx0Var = (yx0) obj4;
                Context context = (Context) obj3;
                atb atbVar = (atb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        fg7.s1(i2).f3(X1, 0, true, new pg1(yx0Var, context, i2, j2, atbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                yx0Var.dismiss();
                bh1.K0(context, i2, connectedbotstarref2, j2, atbVar);
                return;
            case 1:
                ah7 ah7Var = (ah7) obj5;
                Context context2 = (Context) obj3;
                atb atbVar2 = (atb) obj2;
                p31 p31Var = (p31) obj4;
                String str = (String) obj;
                if (str != null) {
                    dx7.g(j);
                    ah7Var.run();
                    qx7.t(context2, this.d, atbVar2, p31Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                y4c y4cVar = ((j4c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        p31 b0 = p31.b0(y4cVar);
                        TLRPC.Chat M0 = y4cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() == 1) {
                            if (ae2.V(M0)) {
                                T2 = gl.T2(ue6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + rgc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                T2 = gl.T2(ue6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + rgc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (ae2.V(M0)) {
                            T2 = gl.T2(ue6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            T2 = gl.T2(ue6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = y4cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) y4cVar).currentAccount;
                    ij.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public rg1(long j, ah7 ah7Var, Context context, int i, atb atbVar, p31 p31Var) {
        this.b = j;
        this.f = ah7Var;
        this.c = context;
        this.d = i;
        this.e = atbVar;
        this.g = p31Var;
    }

    public rg1(j4c j4cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = j4cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
