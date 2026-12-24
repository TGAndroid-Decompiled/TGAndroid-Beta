package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class mh1 implements cqc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public mh1(int i, long j, ry0 ry0Var, k0c k0cVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = ry0Var;
        this.c = context;
        this.b = j;
        this.e = k0cVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder W2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                ry0 ry0Var = (ry0) obj4;
                Context context = (Context) obj3;
                k0c k0cVar = (k0c) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(connectedbotstarref.bot_id));
                    if (Z1 != null) {
                        pk7.u1(i2).h3(Z1, 0, true, new kh1(ry0Var, context, i2, j2, k0cVar, (byte) 1));
                        return;
                    }
                    return;
                }
                ry0Var.dismiss();
                wh1.L0(context, i2, connectedbotstarref2, j2, k0cVar);
                return;
            case 1:
                ki7 ki7Var = (ki7) obj5;
                Context context2 = (Context) obj3;
                k0c k0cVar2 = (k0c) obj2;
                j41 j41Var = (j41) obj4;
                String str = (String) obj;
                if (str != null) {
                    t28.g(j);
                    ki7Var.run();
                    l38.v(context2, this.d, k0cVar2, j41Var, str, null);
                    return;
                }
                return;
            case 2:
                o6b o6bVar = (o6b) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                dv7 dv7Var = (dv7) obj2;
                Boolean bool = (Boolean) obj;
                ((ir2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    j41 U0 = o6bVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(2131624012, 36, wi6.a0(null, null, 2131749514, j47.m(tL_starGiftUnique.num, ',', sb))).j();
                    dv7Var.a(Boolean.FALSE);
                    return;
                }
                int i3 = this.d;
                a9b.v(i3, false).M(j);
                l38.z(i3, tL_starGiftUnique.slug, false, new ir2(o6bVar, dv7Var, i3, tL_starGiftUnique, (byte) 7));
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                scc sccVar = ((ecc) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        j41 b0 = j41.b0(sccVar);
                        TLRPC.Chat M0 = sccVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            W2 = null;
                        } else if (arrayList.size() == 1) {
                            if (bf2.V(M0)) {
                                W2 = bm.W2(wi6.a0("HasBeenAddedToChannel", null, 2131749036, "**" + moc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                W2 = bm.W2(wi6.a0("HasBeenAddedToGroup", null, 2131749035, "**" + moc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (bf2.V(M0)) {
                            W2 = bm.W2(wi6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            W2 = bm.W2(wi6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, W2, null, null).j();
                        return;
                    }
                    TLRPC.Chat M02 = sccVar.getMessagesController().M0(Long.valueOf(j));
                    i = ((e) sccVar).currentAccount;
                    dk.f(i, M02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public mh1(long j, ki7 ki7Var, Context context, int i, k0c k0cVar, j41 j41Var) {
        this.b = j;
        this.f = ki7Var;
        this.c = context;
        this.d = i;
        this.e = k0cVar;
        this.g = j41Var;
    }

    public mh1(o6b o6bVar, ir2 ir2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, dv7 dv7Var, int i, long j) {
        this.f = o6bVar;
        this.g = ir2Var;
        this.c = tL_starGiftUnique;
        this.e = dv7Var;
        this.d = i;
        this.b = j;
    }

    public mh1(ecc eccVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = eccVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
