package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class es2 implements jhe {
    public final byte a;
    public final is2 b;

    public es2(is2 is2Var, byte b) {
        this.a = b;
        this.b = is2Var;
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
        is2 is2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    x51.b0(is2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                arrayList2.add(lce.l(140, is2Var.s));
                if (yg2.y(1, is2Var.M)) {
                    TLRPC.Chat chat = is2Var.M;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751775;
                    } else {
                        i = 2131751774;
                    }
                    lce c = lce.c(141, 2131232527, qo6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(lce.G(2, an.M(14.0f)));
                    arrayList2.add(lce.u(0, qo6.M0(2131751797, null)));
                    arrayList2.add(lce.j(7, is2Var.r));
                    arrayList2.add(lce.G(1, an.M(14.0f)));
                }
                if (yg2.w(2, is2Var.M)) {
                    arrayList2.add(lce.u(3, qo6.M0(2131751795, null)));
                    lce z = lce.z(150, qo6.M0(2131751766, null), qo6.M0(2131751765, null));
                    z.N(is2Var.n);
                    arrayList2.add(z);
                    lce z2 = lce.z(151, qo6.M0(2131751764, null), qo6.M0(2131751763, null));
                    z2.N(!is2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(lce.G(4, an.M(14.0f)));
                }
                if (yg2.N(is2Var.M)) {
                    String M0 = qo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = is2Var.N;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(lce.d(142, 2131232064, M0, str));
                    String M02 = qo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = is2Var.N;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(lce.d(143, 2131231035, M02, str2));
                    String M03 = qo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = is2Var.N;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(lce.d(144, 2131232430, M03, str3));
                }
                arrayList2.add(lce.G(5, an.M(14.0f)));
                lce c2 = lce.c(146, 2131232191, qo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = is2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(lce.x(is2Var.getMessagesController().f2(dm3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
