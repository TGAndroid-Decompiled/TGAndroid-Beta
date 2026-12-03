package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class bp2 implements iic {
    public final byte a;
    public final gp2 b;

    public bp2(gp2 gp2Var, byte b) {
        this.a = b;
        this.b = gp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        gp2 gp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                arrayList.add(bec.l(0, gp2Var.h));
                bec c = bec.c(1, 2131232184, of6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(bec.F(2, ol.M(14.0f)));
                ArrayList arrayList2 = gp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(bec.u(3, of6.M0(2131751926, null)));
                    ArrayList arrayList3 = gp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = gp2Var.getMessagesController().N0(chat.id);
                        bec x = bec.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = of6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = of6.M0(2131748522, null);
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
                    b41.b0(gp2Var).g0(tL_error, false);
                    return;
                } else {
                    wq2.d(0, gp2Var.b, gp2Var);
                    return;
                }
        }
    }
}
