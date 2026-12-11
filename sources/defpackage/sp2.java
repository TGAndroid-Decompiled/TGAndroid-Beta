package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class sp2 implements qkc {
    public final byte a;
    public final wp2 b;

    public sp2(wp2 wp2Var, byte b) {
        this.a = b;
        this.b = wp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        String str;
        String str2;
        int i;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i2 = 0;
        wp2 wp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(wp2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                arrayList2.add(ggc.l(140, wp2Var.s));
                if (ve2.y(1, wp2Var.J)) {
                    TLRPC.Chat chat = wp2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751811;
                    } else {
                        i = 2131751810;
                    }
                    ggc c = ggc.c(141, 2131232522, jh6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(ggc.F(2, am.M(14.0f)));
                    arrayList2.add(ggc.u(0, jh6.M0(2131751833, null)));
                    arrayList2.add(ggc.j(7, wp2Var.r));
                    arrayList2.add(ggc.F(1, am.M(14.0f)));
                }
                if (ve2.w(2, wp2Var.J)) {
                    arrayList2.add(ggc.u(3, jh6.M0(2131751831, null)));
                    ggc z = ggc.z(150, jh6.M0(2131751802, null), jh6.M0(2131751801, null));
                    z.M(wp2Var.n);
                    arrayList2.add(z);
                    ggc z2 = ggc.z(151, jh6.M0(2131751800, null), jh6.M0(2131751799, null));
                    z2.M(!wp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(ggc.F(4, am.M(14.0f)));
                }
                if (ve2.N(wp2Var.J)) {
                    String M0 = jh6.M0(2131751924, null);
                    TLRPC.ChatFull chatFull = wp2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(ggc.d(142, 2131232059, M0, str));
                    String M02 = jh6.M0(2131751854, null);
                    TLRPC.ChatFull chatFull2 = wp2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(ggc.d(143, 2131231034, M02, str2));
                    String M03 = jh6.M0(2131751840, null);
                    TLRPC.ChatFull chatFull3 = wp2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(ggc.d(144, 2131232425, M03, str3));
                }
                arrayList2.add(ggc.F(5, am.M(14.0f)));
                ggc c2 = ggc.c(146, 2131232186, jh6.M0(2131751877, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = wp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(ggc.x(wp2Var.getMessagesController().b2(fi3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
