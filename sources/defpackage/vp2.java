package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class vp2 implements vpc {
    public final byte a;
    public final zp2 b;

    public vp2(zp2 zp2Var, byte b) {
        this.a = b;
        this.b = zp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        zp2 zp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                arrayList.add(ykc.l(0, zp2Var.h));
                ykc c = ykc.c(1, 2131232190, wi6.M0(2131751895, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(ykc.G(2, bm.M(14.0f)));
                ArrayList arrayList2 = zp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(ykc.u(3, wi6.M0(2131751925, null)));
                    ArrayList arrayList3 = zp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = zp2Var.getMessagesController().N0(chat.id);
                        ykc x = ykc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = wi6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = wi6.M0(2131748448, null);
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
                    j41.b0(zp2Var).g0(tL_error, false);
                    return;
                } else {
                    pr2.d(0, zp2Var.b, zp2Var);
                    return;
                }
        }
    }
}
