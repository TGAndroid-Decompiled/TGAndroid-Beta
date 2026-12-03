package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class cp2 implements jic {
    public final byte a;
    public final hp2 b;

    public cp2(hp2 hp2Var, byte b) {
        this.a = b;
        this.b = hp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        hp2 hp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                arrayList.add(cec.l(0, hp2Var.h));
                cec c = cec.c(1, 2131232184, qf6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(cec.F(2, pl.M(14.0f)));
                ArrayList arrayList2 = hp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(cec.u(3, qf6.M0(2131751926, null)));
                    ArrayList arrayList3 = hp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = hp2Var.getMessagesController().N0(chat.id);
                        cec x = cec.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = qf6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = qf6.M0(2131748522, null);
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
                    c41.b0(hp2Var).g0(tL_error, false);
                    return;
                } else {
                    xq2.d(0, hp2Var.b, hp2Var);
                    return;
                }
        }
    }
}
