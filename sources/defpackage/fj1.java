package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class fj1 implements cxc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fj1(int i, long j, h01 h01Var, z6c z6cVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = h01Var;
        this.c = context;
        this.b = j;
        this.e = z6cVar;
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
                h01 h01Var = (h01) obj4;
                Context context = (Context) obj3;
                z6c z6cVar = (z6c) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 == null) {
                    TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(connectedbotstarref.bot_id));
                    if (b2 != null) {
                        cq7.w1(i2).k3(b2, 0, true, new dj1(h01Var, context, i2, j2, z6cVar, (byte) 1));
                        return;
                    }
                    return;
                }
                h01Var.dismiss();
                pj1.S0(context, i2, connectedbotstarref2, j2, z6cVar);
                return;
            case 1:
                gn7 gn7Var = (gn7) obj5;
                Context context2 = (Context) obj3;
                z6c z6cVar2 = (z6c) obj2;
                b61 b61Var = (b61) obj4;
                String str = (String) obj;
                if (str != null) {
                    j88.g(j);
                    gn7Var.run();
                    b98.v(context2, this.d, z6cVar2, b61Var, str, null);
                    return;
                }
                return;
            case 2:
                ndb ndbVar = (ndb) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                z08 z08Var = (z08) obj2;
                Boolean bool = (Boolean) obj;
                ((qt2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    b61 U0 = ndbVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(2131624012, 36, uo6.a0(null, null, 2131749484, jz6.l(tL_starGiftUnique.num, ',', sb))).j();
                    z08Var.a(Boolean.FALSE);
                    return;
                }
                int i3 = this.d;
                zfb.v(i3, false).M(j);
                b98.z(i3, tL_starGiftUnique.slug, false, new qt2(ndbVar, z08Var, i3, tL_starGiftUnique, (byte) 7));
                return;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                gjc gjcVar = ((sic) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        b61 b0 = b61.b0(gjcVar);
                        TLRPC.Chat O0 = gjcVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            W2 = null;
                        } else if (arrayList.size() == 1) {
                            if (fh2.V(O0)) {
                                W2 = cn.W2(uo6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + lvc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                W2 = cn.W2(uo6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + lvc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (fh2.V(O0)) {
                            W2 = cn.W2(uo6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            W2 = cn.W2(uo6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, W2, null, null).j();
                        return;
                    }
                    TLRPC.Chat O02 = gjcVar.getMessagesController().O0(Long.valueOf(j));
                    i = ((e) gjcVar).currentAccount;
                    el.f(i, O02, tL_messages_invitedUsers);
                    return;
                }
                return;
        }
    }

    public fj1(long j, gn7 gn7Var, Context context, int i, z6c z6cVar, b61 b61Var) {
        this.b = j;
        this.f = gn7Var;
        this.c = context;
        this.d = i;
        this.e = z6cVar;
        this.g = b61Var;
    }

    public fj1(ndb ndbVar, qt2 qt2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, z08 z08Var, int i, long j) {
        this.f = ndbVar;
        this.g = qt2Var;
        this.c = tL_starGiftUnique;
        this.e = z08Var;
        this.d = i;
        this.b = j;
    }

    public fj1(sic sicVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = sicVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
