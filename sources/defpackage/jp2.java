package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class jp2 implements iic {
    public final byte a;
    public final np2 b;

    public jp2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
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
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    b41.b0(np2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                arrayList2.add(bec.l(140, np2Var.s));
                if (ne2.y(1, np2Var.J)) {
                    TLRPC.Chat chat = np2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751809;
                    } else {
                        i = 2131751808;
                    }
                    bec c = bec.c(141, 2131232516, of6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(bec.F(2, ol.M(14.0f)));
                    arrayList2.add(bec.u(0, of6.M0(2131751831, null)));
                    arrayList2.add(bec.j(7, np2Var.r));
                    arrayList2.add(bec.F(1, ol.M(14.0f)));
                }
                if (ne2.w(2, np2Var.J)) {
                    arrayList2.add(bec.u(3, of6.M0(2131751829, null)));
                    bec z = bec.z(150, of6.M0(2131751800, null), of6.M0(2131751799, null));
                    z.M(np2Var.n);
                    arrayList2.add(z);
                    bec z2 = bec.z(151, of6.M0(2131751798, null), of6.M0(2131751797, null));
                    z2.M(!np2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(bec.F(4, ol.M(14.0f)));
                }
                if (ne2.N(np2Var.J)) {
                    String M0 = of6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = np2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(bec.d(142, 2131232057, M0, str));
                    String M02 = of6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = np2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(bec.d(143, 2131231034, M02, str2));
                    String M03 = of6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = np2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(bec.d(144, 2131232423, M03, str3));
                }
                arrayList2.add(bec.F(5, ol.M(14.0f)));
                bec c2 = bec.c(146, 2131232184, of6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = np2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(bec.x(np2Var.getMessagesController().b2(uh3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
