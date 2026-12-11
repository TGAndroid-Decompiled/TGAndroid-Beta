package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class lp2 implements qkc {
    public final byte a;
    public final pp2 b;

    public lp2(pp2 pp2Var, byte b) {
        this.a = b;
        this.b = pp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        pp2 pp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                arrayList.add(ggc.l(0, pp2Var.h));
                ggc c = ggc.c(1, 2131232186, jh6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(ggc.F(2, am.M(14.0f)));
                ArrayList arrayList2 = pp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(ggc.u(3, jh6.M0(2131751928, null)));
                    ArrayList arrayList3 = pp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = pp2Var.getMessagesController().N0(chat.id);
                        ggc x = ggc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = jh6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = jh6.M0(2131748506, null);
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
                    m41.b0(pp2Var).g0(tL_error, false);
                    return;
                } else {
                    fr2.d(0, pp2Var.b, pp2Var);
                    return;
                }
        }
    }
}
