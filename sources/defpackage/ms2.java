package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class ms2 implements dyc {
    public final byte a;
    public final qs2 b;

    public ms2(qs2 qs2Var, byte b) {
        this.a = b;
        this.b = qs2Var;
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
        qs2 qs2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d61.b0(qs2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                arrayList2.add(htc.l(140, qs2Var.s));
                if (hh2.y(1, qs2Var.M)) {
                    TLRPC.Chat chat = qs2Var.M;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751775;
                    } else {
                        i = 2131751774;
                    }
                    htc c = htc.c(141, 2131232527, xo6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(htc.G(2, cn.M(14.0f)));
                    arrayList2.add(htc.u(0, xo6.M0(2131751797, null)));
                    arrayList2.add(htc.j(7, qs2Var.r));
                    arrayList2.add(htc.G(1, cn.M(14.0f)));
                }
                if (hh2.w(2, qs2Var.M)) {
                    arrayList2.add(htc.u(3, xo6.M0(2131751795, null)));
                    htc z = htc.z(150, xo6.M0(2131751766, null), xo6.M0(2131751765, null));
                    z.N(qs2Var.n);
                    arrayList2.add(z);
                    htc z2 = htc.z(151, xo6.M0(2131751764, null), xo6.M0(2131751763, null));
                    z2.N(!qs2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(htc.G(4, cn.M(14.0f)));
                }
                if (hh2.N(qs2Var.M)) {
                    String M0 = xo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = qs2Var.N;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(htc.d(142, 2131232064, M0, str));
                    String M02 = xo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = qs2Var.N;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(htc.d(143, 2131231035, M02, str2));
                    String M03 = xo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = qs2Var.N;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(htc.d(144, 2131232430, M03, str3));
                }
                arrayList2.add(htc.G(5, cn.M(14.0f)));
                htc c2 = htc.c(146, 2131232191, xo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = qs2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(htc.x(qs2Var.getMessagesController().e2(km3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
