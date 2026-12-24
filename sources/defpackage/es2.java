package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class es2 implements dyc {
    public final byte a;
    public final js2 b;

    public es2(js2 js2Var, byte b) {
        this.a = b;
        this.b = js2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        js2 js2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                arrayList.add(htc.l(0, js2Var.h));
                htc c = htc.c(1, 2131232191, xo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(htc.G(2, cn.M(14.0f)));
                ArrayList arrayList2 = js2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(htc.u(3, xo6.M0(2131751892, null)));
                    ArrayList arrayList3 = js2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull O0 = js2Var.getMessagesController().O0(chat.id);
                        htc x = htc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (O0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = O0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = xo6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = xo6.M0(2131748415, null);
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
                    d61.b0(js2Var).g0(tL_error, false);
                    return;
                } else {
                    zt2.d(0, js2Var.b, js2Var);
                    return;
                }
        }
    }
}
