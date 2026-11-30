package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t79 implements zec {
    public final byte a;
    public final y79 b;

    public t79(y79 y79Var, byte b) {
        this.a = b;
        this.b = y79Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        y79 y79Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = y79Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = fg3.n(messagePeerVote.peer);
                    TLObject b2 = ce7.s1(y79Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    ly lyVar = new ly(y79Var, n, (byte) 5);
                    int i3 = v79.b;
                    tac K = tac.K(v79.class);
                    K.H = b2;
                    K.C = n;
                    K.A = i2;
                    K.E = lyVar;
                    arrayList.add(K);
                }
                if (!y79Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = w79.b;
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        return;
                    }
                    int i5 = x79.b;
                    arrayList.add(tac.K(x79.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = y79Var.a;
                y79Var.i = false;
                if (tL_messages_votesList != null) {
                    ce7.s1(i6).j4(tL_messages_votesList.users, false);
                    ce7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    y79Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    y79Var.h = z;
                    y79Var.j.addAll(tL_messages_votesList.votes);
                    y79Var.e.run();
                    return;
                }
                y79Var.g = null;
                y79Var.h = true;
                return;
        }
    }
}
