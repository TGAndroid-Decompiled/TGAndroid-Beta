package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class br2 implements rvc {
    public final byte a;
    public final gr2 b;

    public br2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                arrayList.add(zqc.l(0, gr2Var.h));
                zqc c = zqc.c(1, 2131232190, on6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(zqc.G(2, cm.M(14.0f)));
                ArrayList arrayList2 = gr2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(zqc.u(3, on6.M0(2131751928, null)));
                    ArrayList arrayList3 = gr2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = gr2Var.getMessagesController().N0(chat.id);
                        zqc x = zqc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = on6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = on6.M0(2131748461, null);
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
                    d51.b0(gr2Var).g0(tL_error, false);
                    return;
                } else {
                    ws2.d(0, gr2Var.b, gr2Var);
                    return;
                }
        }
    }
}
