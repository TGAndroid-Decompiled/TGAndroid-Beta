package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class rg1 implements phc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public rg1(int i, long j, yx0 yx0Var, vsb vsbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = yx0Var;
        this.c = context;
        this.b = j;
        this.e = vsbVar;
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
                vsb vsbVar = (vsb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        fg7.s1(i2).f3(X1, 0, true, new pg1(yx0Var, context, i2, j2, vsbVar, (byte) 1));
                        return;
                    }
                    return;
                }
                yx0Var.dismiss();
                bh1.J0(context, i2, connectedbotstarref2, j2, vsbVar);
                return;
            case 1:
                yg7 yg7Var = (yg7) obj5;
                Context context2 = (Context) obj3;
                vsb vsbVar2 = (vsb) obj2;
                p31 p31Var = (p31) obj4;
                String str = (String) obj;
                if (str != null) {
                    zw7.g(j);
                    yg7Var.run();
                    mx7.t(context2, this.d, vsbVar2, p31Var, str, null);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                t4c t4cVar = ((e4c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        p31 b0 = p31.b0(t4cVar);
                        TLRPC.Chat M0 = t4cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() == 1) {
                            if (ae2.V(M0)) {
                                T2 = gl.T2(ue6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + lgc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                T2 = gl.T2(ue6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + lgc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (ae2.V(M0)) {
                            T2 = gl.T2(ue6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            T2 = gl.T2(ue6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = t4cVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) t4cVar).currentAccount;
                    ij.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public rg1(long j, yg7 yg7Var, Context context, int i, vsb vsbVar, p31 p31Var) {
        this.b = j;
        this.f = yg7Var;
        this.c = context;
        this.d = i;
        this.e = vsbVar;
        this.g = p31Var;
    }

    public rg1(e4c e4cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = e4cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
