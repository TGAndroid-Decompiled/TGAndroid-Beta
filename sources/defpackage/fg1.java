package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class fg1 implements ngc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fg1(int i, long j, nx0 nx0Var, trb trbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = nx0Var;
        this.c = context;
        this.b = j;
        this.e = trbVar;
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
                trb trbVar = (trb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ef7.s1(i2).f3(X1, 0, true, new dg1(nx0Var, context, i2, j2, trbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                nx0Var.dismiss();
                pg1.J0(context, i2, connectedbotstarref2, j2, trbVar);
                return;
            case 1:
                qf7 qf7Var = (qf7) obj5;
                Context context2 = (Context) obj3;
                trb trbVar2 = (trb) obj2;
                e31 e31Var = (e31) obj4;
                String str = (String) obj;
                if (str != null) {
                    yv7.g(j);
                    qf7Var.run();
                    lw7.t(context2, this.d, trbVar2, e31Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                r3c r3cVar = ((b3c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        e31 b0 = e31.b0(r3cVar);
                        TLRPC.Chat M0 = r3cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() == 1) {
                            if (gd2.V(M0)) {
                                T2 = hl.T2(xd6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + jfc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                T2 = hl.T2(xd6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + jfc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (gd2.V(M0)) {
                            T2 = hl.T2(xd6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            T2 = hl.T2(xd6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = r3cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) r3cVar).currentAccount;
                    jj.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public fg1(long j, qf7 qf7Var, Context context, int i, trb trbVar, e31 e31Var) {
        this.b = j;
        this.f = qf7Var;
        this.c = context;
        this.d = i;
        this.e = trbVar;
        this.g = e31Var;
    }

    public fg1(b3c b3cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = b3cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
