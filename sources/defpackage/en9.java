package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class en9 implements dyc {
    public final byte a;
    public final jn9 b;

    public en9(jn9 jn9Var, byte b) {
        this.a = b;
        this.b = jn9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        jn9 jn9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = jn9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = km3.n(messagePeerVote.peer);
                    TLObject e2 = pq7.v1(jn9Var.a).e2(n);
                    int i2 = messagePeerVote.date;
                    c10 c10Var = new c10(jn9Var, n, (byte) 5);
                    int i3 = gn9.b;
                    htc M = htc.M(gn9.class);
                    M.H = e2;
                    M.C = n;
                    M.A = i2;
                    M.E = c10Var;
                    arrayList.add(M);
                }
                if (!jn9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = hn9.b;
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        return;
                    }
                    int i5 = in9.b;
                    arrayList.add(htc.M(in9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = jn9Var.a;
                jn9Var.i = false;
                if (tL_messages_votesList != null) {
                    pq7.v1(i6).o4(tL_messages_votesList.users, false);
                    pq7.v1(i6).h4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    jn9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    jn9Var.h = z;
                    jn9Var.j.addAll(tL_messages_votesList.votes);
                    jn9Var.e.run();
                    return;
                }
                jn9Var.g = null;
                jn9Var.h = true;
                return;
        }
    }
}
