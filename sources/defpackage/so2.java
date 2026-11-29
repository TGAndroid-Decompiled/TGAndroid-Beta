package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class so2 implements kfc {
    public final byte a;
    public final wo2 b;

    public so2(wo2 wo2Var, byte b) {
        this.a = b;
        this.b = wo2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                arrayList.add(ebc.l(0, wo2Var.h));
                ebc c = ebc.c(1, 2131232182, nd6.M0(2131751872, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(ebc.E(2, hm.L(14.0f)));
                ArrayList arrayList2 = wo2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(ebc.t(3, nd6.M0(2131751902, null)));
                    ArrayList arrayList3 = wo2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull O0 = wo2Var.getMessagesController().O0(chat.id);
                        ebc w = ebc.w(chat);
                        long j = chat.id;
                        w.d = (int) (j ^ (j >>> 32));
                        if (O0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = O0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = nd6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = nd6.M0(2131748501, null);
                        }
                        w.n = M0;
                        arrayList.add(w);
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d41.b0(wo2Var).g0(tL_error, false);
                    return;
                } else {
                    mq2.d(0, wo2Var.b, wo2Var);
                    return;
                }
        }
    }
}
