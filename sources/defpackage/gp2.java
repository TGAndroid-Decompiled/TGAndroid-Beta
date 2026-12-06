package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class gp2 implements fkc {
    public final byte a;
    public final lp2 b;

    public gp2(lp2 lp2Var, byte b) {
        this.a = b;
        this.b = lp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        lp2 lp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                arrayList.add(yfc.l(0, lp2Var.h));
                yfc c = yfc.c(1, 2131232184, fg6.M0(2131751897, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(yfc.F(2, ul.M(14.0f)));
                ArrayList arrayList2 = lp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(yfc.u(3, fg6.M0(2131751927, null)));
                    ArrayList arrayList3 = lp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = lp2Var.getMessagesController().N0(chat.id);
                        yfc x = yfc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = fg6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = fg6.M0(2131748523, null);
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
                    h41.b0(lp2Var).g0(tL_error, false);
                    return;
                } else {
                    br2.d(0, lp2Var.b, lp2Var);
                    return;
                }
        }
    }
}
