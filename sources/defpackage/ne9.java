package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ne9 implements smc {
    public final byte a;
    public final se9 b;

    public ne9(se9 se9Var, byte b) {
        this.a = b;
        this.b = se9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        se9 se9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar = (tjc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = se9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = si3.n(messagePeerVote.peer);
                    TLObject b2 = mj7.s1(se9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    wz wzVar = new wz(se9Var, n, (byte) 5);
                    int i3 = pe9.b;
                    iic M = iic.M(pe9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = wzVar;
                    arrayList.add(M);
                }
                if (!se9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = qe9.b;
                        arrayList.add(iic.M(qe9.class));
                        arrayList.add(iic.M(qe9.class));
                        arrayList.add(iic.M(qe9.class));
                        arrayList.add(iic.M(qe9.class));
                        arrayList.add(iic.M(qe9.class));
                        return;
                    }
                    int i5 = re9.b;
                    arrayList.add(iic.M(re9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = se9Var.a;
                se9Var.i = false;
                if (tL_messages_votesList != null) {
                    mj7.s1(i6).k4(tL_messages_votesList.users, false);
                    mj7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    se9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    se9Var.h = z;
                    se9Var.j.addAll(tL_messages_votesList.votes);
                    se9Var.e.run();
                    return;
                }
                se9Var.g = null;
                se9Var.h = true;
                return;
        }
    }
}
