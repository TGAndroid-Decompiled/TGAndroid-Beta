package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class cq2 implements vpc {
    public final byte a;
    public final gq2 b;

    public cq2(gq2 gq2Var, byte b) {
        this.a = b;
        this.b = gq2Var;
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
        gq2 gq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    j41.b0(gq2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                arrayList2.add(ykc.l(140, gq2Var.s));
                if (bf2.y(1, gq2Var.J)) {
                    TLRPC.Chat chat = gq2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751808;
                    } else {
                        i = 2131751807;
                    }
                    ykc c = ykc.c(141, 2131232526, wi6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(ykc.G(2, bm.M(14.0f)));
                    arrayList2.add(ykc.u(0, wi6.M0(2131751830, null)));
                    arrayList2.add(ykc.j(7, gq2Var.r));
                    arrayList2.add(ykc.G(1, bm.M(14.0f)));
                }
                if (bf2.w(2, gq2Var.J)) {
                    arrayList2.add(ykc.u(3, wi6.M0(2131751828, null)));
                    ykc z = ykc.z(150, wi6.M0(2131751799, null), wi6.M0(2131751798, null));
                    z.N(gq2Var.n);
                    arrayList2.add(z);
                    ykc z2 = ykc.z(151, wi6.M0(2131751797, null), wi6.M0(2131751796, null));
                    z2.N(!gq2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(ykc.G(4, bm.M(14.0f)));
                }
                if (bf2.N(gq2Var.J)) {
                    String M0 = wi6.M0(2131751921, null);
                    TLRPC.ChatFull chatFull = gq2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(ykc.d(142, 2131232063, M0, str));
                    String M02 = wi6.M0(2131751851, null);
                    TLRPC.ChatFull chatFull2 = gq2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(ykc.d(143, 2131231034, M02, str2));
                    String M03 = wi6.M0(2131751837, null);
                    TLRPC.ChatFull chatFull3 = gq2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(ykc.d(144, 2131232429, M03, str3));
                }
                arrayList2.add(ykc.G(5, bm.M(14.0f)));
                ykc c2 = ykc.c(146, 2131232190, wi6.M0(2131751874, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = gq2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(ykc.x(gq2Var.getMessagesController().d2(qi3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
