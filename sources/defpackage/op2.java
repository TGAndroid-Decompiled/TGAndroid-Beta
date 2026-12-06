package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class op2 implements fkc {
    public final byte a;
    public final sp2 b;

    public op2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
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
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    h41.b0(sp2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                arrayList2.add(yfc.l(140, sp2Var.s));
                if (se2.y(1, sp2Var.J)) {
                    TLRPC.Chat chat = sp2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751810;
                    } else {
                        i = 2131751809;
                    }
                    yfc c = yfc.c(141, 2131232520, fg6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(yfc.F(2, ul.M(14.0f)));
                    arrayList2.add(yfc.u(0, fg6.M0(2131751832, null)));
                    arrayList2.add(yfc.j(7, sp2Var.r));
                    arrayList2.add(yfc.F(1, ul.M(14.0f)));
                }
                if (se2.w(2, sp2Var.J)) {
                    arrayList2.add(yfc.u(3, fg6.M0(2131751830, null)));
                    yfc z = yfc.z(150, fg6.M0(2131751801, null), fg6.M0(2131751800, null));
                    z.M(sp2Var.n);
                    arrayList2.add(z);
                    yfc z2 = yfc.z(151, fg6.M0(2131751799, null), fg6.M0(2131751798, null));
                    z2.M(!sp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(yfc.F(4, ul.M(14.0f)));
                }
                if (se2.N(sp2Var.J)) {
                    String M0 = fg6.M0(2131751923, null);
                    TLRPC.ChatFull chatFull = sp2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(yfc.d(142, 2131232057, M0, str));
                    String M02 = fg6.M0(2131751853, null);
                    TLRPC.ChatFull chatFull2 = sp2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(yfc.d(143, 2131231034, M02, str2));
                    String M03 = fg6.M0(2131751839, null);
                    TLRPC.ChatFull chatFull3 = sp2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(yfc.d(144, 2131232423, M03, str3));
                }
                arrayList2.add(yfc.F(5, ul.M(14.0f)));
                yfc c2 = yfc.c(146, 2131232184, fg6.M0(2131751876, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = sp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(yfc.x(sp2Var.getMessagesController().b2(ai3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
