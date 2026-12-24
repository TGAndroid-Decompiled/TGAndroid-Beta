package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class hj1 implements kyc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public hj1(int i, long j, i01 i01Var, h8c h8cVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = i01Var;
        this.c = context;
        this.b = j;
        this.e = h8cVar;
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
                i01 i01Var = (i01) obj4;
                Context context = (Context) obj3;
                h8c h8cVar = (h8c) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(connectedbotstarref.bot_id));
                    if (a2 != null) {
                        pq7.v1(i2).j3(a2, 0, true, new fj1(i01Var, context, i2, j2, h8cVar, (byte) 1));
                        return;
                    }
                    return;
                }
                i01Var.dismiss();
                rj1.S0(context, i2, connectedbotstarref2, j2, h8cVar);
                return;
            case 1:
                vn7 vn7Var = (vn7) obj5;
                Context context2 = (Context) obj3;
                h8c h8cVar2 = (h8c) obj2;
                d61 d61Var = (d61) obj4;
                String str = (String) obj;
                if (str != null) {
                    g98.g(j);
                    vn7Var.run();
                    z98.v(context2, this.d, h8cVar2, d61Var, str, null);
                    return;
                }
                return;
            case 2:
                meb mebVar = (meb) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                n18 n18Var = (n18) obj2;
                Boolean bool = (Boolean) obj;
                ((st2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    d61 U0 = mebVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(2131624012, 36, xo6.a0(null, null, 2131749481, yz6.k(tL_starGiftUnique.num, ',', sb))).j();
                    n18Var.a(Boolean.FALSE);
                    return;
                }
                int i3 = this.d;
                ygb.v(i3, false).M(j);
                z98.z(i3, tL_starGiftUnique.slug, false, new st2(mebVar, n18Var, i3, tL_starGiftUnique, (byte) 7));
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                qkc qkcVar = ((ckc) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        d61 b0 = d61.b0(qkcVar);
                        TLRPC.Chat N0 = qkcVar.getMessagesController().N0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            W2 = null;
                        } else if (arrayList.size() == 1) {
                            if (hh2.V(N0)) {
                                W2 = cn.W2(xo6.a0("HasBeenAddedToChannel", null, 2131749003, "**" + uwc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                W2 = cn.W2(xo6.a0("HasBeenAddedToGroup", null, 2131749002, "**" + uwc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (hh2.V(N0)) {
                            W2 = cn.W2(xo6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            W2 = cn.W2(xo6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, W2, null, null).j();
                        return;
                    }
                    TLRPC.Chat N02 = qkcVar.getMessagesController().N0(Long.valueOf(j));
                    i = ((e) qkcVar).currentAccount;
                    el.f(i, N02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public hj1(long j, vn7 vn7Var, Context context, int i, h8c h8cVar, d61 d61Var) {
        this.b = j;
        this.f = vn7Var;
        this.c = context;
        this.d = i;
        this.e = h8cVar;
        this.g = d61Var;
    }

    public hj1(meb mebVar, st2 st2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, n18 n18Var, int i, long j) {
        this.f = mebVar;
        this.g = st2Var;
        this.c = tL_starGiftUnique;
        this.e = n18Var;
        this.d = i;
        this.b = j;
    }

    public hj1(ckc ckcVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = ckcVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
