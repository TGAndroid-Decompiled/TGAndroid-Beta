package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class cs2 implements vwc {
    public final byte a;
    public final hs2 b;

    public cs2(hs2 hs2Var, byte b) {
        this.a = b;
        this.b = hs2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        hs2 hs2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                arrayList.add(yrc.l(0, hs2Var.h));
                yrc c = yrc.c(1, 2131232191, uo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(yrc.G(2, cn.M(14.0f)));
                ArrayList arrayList2 = hs2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(yrc.u(3, uo6.M0(2131751892, null)));
                    ArrayList arrayList3 = hs2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull P0 = hs2Var.getMessagesController().P0(chat.id);
                        yrc x = yrc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = P0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = uo6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = uo6.M0(2131748418, null);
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
                    b61.b0(hs2Var).g0(tL_error, false);
                    return;
                } else {
                    xt2.d(0, hs2Var.b, hs2Var);
                    return;
                }
        }
    }
}
