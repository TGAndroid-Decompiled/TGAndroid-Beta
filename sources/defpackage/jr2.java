package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class jr2 implements rvc {
    public final byte a;
    public final nr2 b;

    public jr2(nr2 nr2Var, byte b) {
        this.a = b;
        this.b = nr2Var;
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
        nr2 nr2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d51.b0(nr2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                arrayList2.add(zqc.l(140, nr2Var.s));
                if (dg2.y(1, nr2Var.M)) {
                    TLRPC.Chat chat = nr2Var.M;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751811;
                    } else {
                        i = 2131751810;
                    }
                    zqc c = zqc.c(141, 2131232526, on6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(zqc.G(2, cm.M(14.0f)));
                    arrayList2.add(zqc.u(0, on6.M0(2131751833, null)));
                    arrayList2.add(zqc.j(7, nr2Var.r));
                    arrayList2.add(zqc.G(1, cm.M(14.0f)));
                }
                if (dg2.w(2, nr2Var.M)) {
                    arrayList2.add(zqc.u(3, on6.M0(2131751831, null)));
                    zqc z = zqc.z(150, on6.M0(2131751802, null), on6.M0(2131751801, null));
                    z.N(nr2Var.n);
                    arrayList2.add(z);
                    zqc z2 = zqc.z(151, on6.M0(2131751800, null), on6.M0(2131751799, null));
                    z2.N(!nr2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(zqc.G(4, cm.M(14.0f)));
                }
                if (dg2.N(nr2Var.M)) {
                    String M0 = on6.M0(2131751924, null);
                    TLRPC.ChatFull chatFull = nr2Var.N;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(zqc.d(142, 2131232063, M0, str));
                    String M02 = on6.M0(2131751854, null);
                    TLRPC.ChatFull chatFull2 = nr2Var.N;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(zqc.d(143, 2131231034, M02, str2));
                    String M03 = on6.M0(2131751840, null);
                    TLRPC.ChatFull chatFull3 = nr2Var.N;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(zqc.d(144, 2131232429, M03, str3));
                }
                arrayList2.add(zqc.G(5, cm.M(14.0f)));
                zqc c2 = zqc.c(146, 2131232190, on6.M0(2131751877, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = nr2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(zqc.x(nr2Var.getMessagesController().b2(gl3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
