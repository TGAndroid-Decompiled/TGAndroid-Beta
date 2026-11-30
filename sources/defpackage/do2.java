package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class do2 implements ggc {
    public final byte a;
    public final ho2 b;

    public do2(ho2 ho2Var, byte b) {
        this.a = b;
        this.b = ho2Var;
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
        ho2 ho2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(ho2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                arrayList2.add(acc.l(140, ho2Var.s));
                if (gd2.y(1, ho2Var.J)) {
                    TLRPC.Chat chat = ho2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751809;
                    } else {
                        i = 2131751808;
                    }
                    acc c = acc.c(141, 2131232515, xd6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(acc.E(2, hl.M(14.0f)));
                    arrayList2.add(acc.t(0, xd6.M0(2131751831, null)));
                    arrayList2.add(acc.j(7, ho2Var.r));
                    arrayList2.add(acc.E(1, hl.M(14.0f)));
                }
                if (gd2.w(2, ho2Var.J)) {
                    arrayList2.add(acc.t(3, xd6.M0(2131751829, null)));
                    acc y = acc.y(150, xd6.M0(2131751800, null), xd6.M0(2131751799, null));
                    y.L(ho2Var.n);
                    arrayList2.add(y);
                    acc y2 = acc.y(151, xd6.M0(2131751798, null), xd6.M0(2131751797, null));
                    y2.L(!ho2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(acc.E(4, hl.M(14.0f)));
                }
                if (gd2.N(ho2Var.J)) {
                    String M0 = xd6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = ho2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(acc.d(142, 2131232057, M0, str));
                    String M02 = xd6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = ho2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(acc.d(143, 2131231034, M02, str2));
                    String M03 = xd6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = ho2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(acc.d(144, 2131232423, M03, str3));
                }
                arrayList2.add(acc.E(5, hl.M(14.0f)));
                acc c2 = acc.c(146, 2131232184, xd6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = ho2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(acc.w(ho2Var.getMessagesController().b2(ig3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
