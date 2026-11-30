package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class co2 implements zec {
    public final byte a;
    public final go2 b;

    public co2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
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
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(go2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                arrayList2.add(tac.l(140, go2Var.s));
                if (fd2.y(1, go2Var.J)) {
                    TLRPC.Chat chat = go2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751809;
                    } else {
                        i = 2131751808;
                    }
                    tac c = tac.c(141, 2131232515, sc6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(tac.E(2, gl.M(14.0f)));
                    arrayList2.add(tac.t(0, sc6.M0(2131751831, null)));
                    arrayList2.add(tac.j(7, go2Var.r));
                    arrayList2.add(tac.E(1, gl.M(14.0f)));
                }
                if (fd2.w(2, go2Var.J)) {
                    arrayList2.add(tac.t(3, sc6.M0(2131751829, null)));
                    tac y = tac.y(150, sc6.M0(2131751800, null), sc6.M0(2131751799, null));
                    y.L(go2Var.n);
                    arrayList2.add(y);
                    tac y2 = tac.y(151, sc6.M0(2131751798, null), sc6.M0(2131751797, null));
                    y2.L(!go2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(tac.E(4, gl.M(14.0f)));
                }
                if (fd2.N(go2Var.J)) {
                    String M0 = sc6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = go2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(tac.d(142, 2131232057, M0, str));
                    String M02 = sc6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = go2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(tac.d(143, 2131231034, M02, str2));
                    String M03 = sc6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = go2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(tac.d(144, 2131232423, M03, str3));
                }
                arrayList2.add(tac.E(5, gl.M(14.0f)));
                tac c2 = tac.c(146, 2131232184, sc6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = go2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(tac.w(go2Var.getMessagesController().b2(fg3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
