package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class vn2 implements zec {
    public final byte a;
    public final zn2 b;

    public vn2(zn2 zn2Var, byte b) {
        this.a = b;
        this.b = zn2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        zn2 zn2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                arrayList.add(tac.l(0, zn2Var.h));
                tac c = tac.c(1, 2131232184, sc6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(tac.E(2, gl.M(14.0f)));
                ArrayList arrayList2 = zn2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(tac.t(3, sc6.M0(2131751926, null)));
                    ArrayList arrayList3 = zn2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = zn2Var.getMessagesController().N0(chat.id);
                        tac w = tac.w(chat);
                        long j = chat.id;
                        w.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = sc6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = sc6.M0(2131748525, null);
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
                    e31.b0(zn2Var).g0(tL_error, false);
                    return;
                } else {
                    pp2.d(0, zn2Var.b, zn2Var);
                    return;
                }
        }
    }
}
