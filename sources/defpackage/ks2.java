package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class ks2 implements vwc {
    public final byte a;
    public final os2 b;

    public ks2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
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
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    b61.b0(os2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                arrayList2.add(yrc.l(140, os2Var.s));
                if (fh2.y(1, os2Var.M)) {
                    TLRPC.Chat chat = os2Var.M;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751775;
                    } else {
                        i = 2131751774;
                    }
                    yrc c = yrc.c(141, 2131232527, uo6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(yrc.G(2, cn.M(14.0f)));
                    arrayList2.add(yrc.u(0, uo6.M0(2131751797, null)));
                    arrayList2.add(yrc.j(7, os2Var.r));
                    arrayList2.add(yrc.G(1, cn.M(14.0f)));
                }
                if (fh2.w(2, os2Var.M)) {
                    arrayList2.add(yrc.u(3, uo6.M0(2131751795, null)));
                    yrc z = yrc.z(150, uo6.M0(2131751766, null), uo6.M0(2131751765, null));
                    z.N(os2Var.n);
                    arrayList2.add(z);
                    yrc z2 = yrc.z(151, uo6.M0(2131751764, null), uo6.M0(2131751763, null));
                    z2.N(!os2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(yrc.G(4, cn.M(14.0f)));
                }
                if (fh2.N(os2Var.M)) {
                    String M0 = uo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = os2Var.N;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(yrc.d(142, 2131232064, M0, str));
                    String M02 = uo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = os2Var.N;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(yrc.d(143, 2131231035, M02, str2));
                    String M03 = uo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = os2Var.N;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(yrc.d(144, 2131232430, M03, str3));
                }
                arrayList2.add(yrc.G(5, cn.M(14.0f)));
                yrc c2 = yrc.c(146, 2131232191, uo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = os2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(yrc.x(os2Var.getMessagesController().f2(im3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
