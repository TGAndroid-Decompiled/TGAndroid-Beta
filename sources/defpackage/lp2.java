package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class lp2 implements zkc {
    public final byte a;
    public final qp2 b;

    public lp2(qp2 qp2Var, byte b) {
        this.a = b;
        this.b = qp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        qp2 qp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                arrayList.add(sgc.l(0, qp2Var.h));
                sgc c = sgc.c(1, 2131232186, kh6.M0(2131751897, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(sgc.F(2, bm.M(14.0f)));
                ArrayList arrayList2 = qp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(sgc.u(3, kh6.M0(2131751927, null)));
                    ArrayList arrayList3 = qp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = qp2Var.getMessagesController().N0(chat.id);
                        sgc x = sgc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = kh6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = kh6.M0(2131748514, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(qp2Var).g0(tL_error, false);
                    return;
                } else {
                    gr2.d(0, qp2Var.b, qp2Var);
                    return;
                }
        }
    }
}
