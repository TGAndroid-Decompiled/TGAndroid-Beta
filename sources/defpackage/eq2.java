package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class eq2 implements vmc {
    public final byte a;
    public final iq2 b;

    public eq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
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
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(iq2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                arrayList2.add(kic.l(140, iq2Var.s));
                if (bf2.y(1, iq2Var.J)) {
                    TLRPC.Chat chat = iq2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751811;
                    } else {
                        i = 2131751810;
                    }
                    kic c = kic.c(141, 2131232522, ki6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(kic.G(2, bm.M(14.0f)));
                    arrayList2.add(kic.u(0, ki6.M0(2131751833, null)));
                    arrayList2.add(kic.j(7, iq2Var.r));
                    arrayList2.add(kic.G(1, bm.M(14.0f)));
                }
                if (bf2.w(2, iq2Var.J)) {
                    arrayList2.add(kic.u(3, ki6.M0(2131751831, null)));
                    kic z = kic.z(150, ki6.M0(2131751802, null), ki6.M0(2131751801, null));
                    z.N(iq2Var.n);
                    arrayList2.add(z);
                    kic z2 = kic.z(151, ki6.M0(2131751800, null), ki6.M0(2131751799, null));
                    z2.N(!iq2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(kic.G(4, bm.M(14.0f)));
                }
                if (bf2.N(iq2Var.J)) {
                    String M0 = ki6.M0(2131751924, null);
                    TLRPC.ChatFull chatFull = iq2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(kic.d(142, 2131232059, M0, str));
                    String M02 = ki6.M0(2131751854, null);
                    TLRPC.ChatFull chatFull2 = iq2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(kic.d(143, 2131231034, M02, str2));
                    String M03 = ki6.M0(2131751840, null);
                    TLRPC.ChatFull chatFull3 = iq2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(kic.d(144, 2131232425, M03, str3));
                }
                arrayList2.add(kic.G(5, bm.M(14.0f)));
                kic c2 = kic.c(146, 2131232186, ki6.M0(2131751877, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = iq2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(kic.x(iq2Var.getMessagesController().b2(si3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
