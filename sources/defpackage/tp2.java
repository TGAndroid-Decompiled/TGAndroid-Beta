package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class tp2 implements zkc {
    public final byte a;
    public final xp2 b;

    public tp2(xp2 xp2Var, byte b) {
        this.a = b;
        this.b = xp2Var;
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
        xp2 xp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(xp2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                arrayList2.add(sgc.l(140, xp2Var.s));
                if (we2.y(1, xp2Var.J)) {
                    TLRPC.Chat chat = xp2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751810;
                    } else {
                        i = 2131751809;
                    }
                    sgc c = sgc.c(141, 2131232522, kh6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(sgc.F(2, bm.M(14.0f)));
                    arrayList2.add(sgc.u(0, kh6.M0(2131751832, null)));
                    arrayList2.add(sgc.j(7, xp2Var.r));
                    arrayList2.add(sgc.F(1, bm.M(14.0f)));
                }
                if (we2.w(2, xp2Var.J)) {
                    arrayList2.add(sgc.u(3, kh6.M0(2131751830, null)));
                    sgc z = sgc.z(150, kh6.M0(2131751801, null), kh6.M0(2131751800, null));
                    z.M(xp2Var.n);
                    arrayList2.add(z);
                    sgc z2 = sgc.z(151, kh6.M0(2131751799, null), kh6.M0(2131751798, null));
                    z2.M(!xp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(sgc.F(4, bm.M(14.0f)));
                }
                if (we2.N(xp2Var.J)) {
                    String M0 = kh6.M0(2131751923, null);
                    TLRPC.ChatFull chatFull = xp2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(sgc.d(142, 2131232059, M0, str));
                    String M02 = kh6.M0(2131751853, null);
                    TLRPC.ChatFull chatFull2 = xp2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(sgc.d(143, 2131231034, M02, str2));
                    String M03 = kh6.M0(2131751839, null);
                    TLRPC.ChatFull chatFull3 = xp2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(sgc.d(144, 2131232425, M03, str3));
                }
                arrayList2.add(sgc.F(5, bm.M(14.0f)));
                sgc c2 = sgc.c(146, 2131232186, kh6.M0(2131751876, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = xp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(sgc.x(xp2Var.getMessagesController().b2(gi3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
