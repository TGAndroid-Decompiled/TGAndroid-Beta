package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class oo2 implements ohc {
    public final byte a;
    public final to2 b;

    public oo2(to2 to2Var, byte b) {
        this.a = b;
        this.b = to2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        to2 to2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                arrayList.add(hdc.l(0, to2Var.h));
                hdc c = hdc.c(1, 2131232184, ue6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(hdc.F(2, gl.M(14.0f)));
                ArrayList arrayList2 = to2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(hdc.u(3, ue6.M0(2131751926, null)));
                    ArrayList arrayList3 = to2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = to2Var.getMessagesController().N0(chat.id);
                        hdc x = hdc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = ue6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = ue6.M0(2131748525, null);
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
                    p31.b0(to2Var).g0(tL_error, false);
                    return;
                } else {
                    jq2.d(0, to2Var.b, to2Var);
                    return;
                }
        }
    }
}
