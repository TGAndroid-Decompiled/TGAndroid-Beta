package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class eh1 implements pic {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public eh1(int i, long j, ky0 ky0Var, rtb rtbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = ky0Var;
        this.c = context;
        this.b = j;
        this.e = rtbVar;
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
                rtb rtbVar = (rtb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        yg7.s1(i2).e3(X1, 0, true, new ch1(ky0Var, context, i2, j2, rtbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                ky0Var.dismiss();
                oh1.K0(context, i2, connectedbotstarref2, j2, rtbVar);
                return;
            case 1:
                th7 th7Var = (th7) obj5;
                Context context2 = (Context) obj3;
                rtb rtbVar2 = (rtb) obj2;
                b41 b41Var = (b41) obj4;
                String str = (String) obj;
                if (str != null) {
                    sx7.g(j);
                    th7Var.run();
                    fy7.t(context2, this.d, rtbVar2, b41Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                q5c q5cVar = ((b5c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        b41 b0 = b41.b0(q5cVar);
                        TLRPC.Chat M0 = q5cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() == 1) {
                            if (ne2.V(M0)) {
                                T2 = ol.T2(of6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + lhc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                T2 = ol.T2(of6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + lhc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (ne2.V(M0)) {
                            T2 = ol.T2(of6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            T2 = ol.T2(of6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = q5cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) q5cVar).currentAccount;
                    qj.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public eh1(long j, th7 th7Var, Context context, int i, rtb rtbVar, b41 b41Var) {
        this.b = j;
        this.f = th7Var;
        this.c = context;
        this.d = i;
        this.e = rtbVar;
        this.g = b41Var;
    }

    public eh1(b5c b5cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = b5cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
