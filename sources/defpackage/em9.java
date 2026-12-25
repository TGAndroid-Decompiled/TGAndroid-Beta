package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class em9 implements vwc {
    public final byte a;
    public final jm9 b;

    public em9(jm9 jm9Var, byte b) {
        this.a = b;
        this.b = jm9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        jm9 jm9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = jm9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = im3.n(messagePeerVote.peer);
                    TLObject f2 = cq7.w1(jm9Var.a).f2(n);
                    int i2 = messagePeerVote.date;
                    c10 c10Var = new c10(jm9Var, n, (byte) 5);
                    int i3 = gm9.b;
                    yrc M = yrc.M(gm9.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = c10Var;
                    arrayList.add(M);
                }
                if (!jm9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = hm9.b;
                        arrayList.add(yrc.M(hm9.class));
                        arrayList.add(yrc.M(hm9.class));
                        arrayList.add(yrc.M(hm9.class));
                        arrayList.add(yrc.M(hm9.class));
                        arrayList.add(yrc.M(hm9.class));
                        return;
                    }
                    int i5 = im9.b;
                    arrayList.add(yrc.M(im9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = jm9Var.a;
                jm9Var.i = false;
                if (tL_messages_votesList != null) {
                    cq7.w1(i6).p4(tL_messages_votesList.users, false);
                    cq7.w1(i6).i4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    jm9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    jm9Var.h = z;
                    jm9Var.j.addAll(tL_messages_votesList.votes);
                    jm9Var.e.run();
                    return;
                }
                jm9Var.g = null;
                jm9Var.h = true;
                return;
        }
    }
}
