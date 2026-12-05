package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class kp2 implements yjc {
    public final byte a;
    public final op2 b;

    public kp2(op2 op2Var, byte b) {
        this.a = b;
        this.b = op2Var;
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
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    c41.b0(op2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                ahc ahcVar = (ahc) obj2;
                arrayList2.add(rfc.l(140, op2Var.s));
                if (ne2.y(1, op2Var.J)) {
                    TLRPC.Chat chat = op2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751809;
                    } else {
                        i = 2131751808;
                    }
                    rfc c = rfc.c(141, 2131232520, ag6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(rfc.F(2, pl.M(14.0f)));
                    arrayList2.add(rfc.u(0, ag6.M0(2131751831, null)));
                    arrayList2.add(rfc.j(7, op2Var.r));
                    arrayList2.add(rfc.F(1, pl.M(14.0f)));
                }
                if (ne2.w(2, op2Var.J)) {
                    arrayList2.add(rfc.u(3, ag6.M0(2131751829, null)));
                    rfc z = rfc.z(150, ag6.M0(2131751800, null), ag6.M0(2131751799, null));
                    z.M(op2Var.n);
                    arrayList2.add(z);
                    rfc z2 = rfc.z(151, ag6.M0(2131751798, null), ag6.M0(2131751797, null));
                    z2.M(!op2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(rfc.F(4, pl.M(14.0f)));
                }
                if (ne2.N(op2Var.J)) {
                    String M0 = ag6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = op2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(rfc.d(142, 2131232057, M0, str));
                    String M02 = ag6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = op2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(rfc.d(143, 2131231034, M02, str2));
                    String M03 = ag6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = op2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(rfc.d(144, 2131232423, M03, str3));
                }
                arrayList2.add(rfc.F(5, pl.M(14.0f)));
                rfc c2 = rfc.c(146, 2131232184, ag6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = op2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(rfc.x(op2Var.getMessagesController().b2(uh3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
