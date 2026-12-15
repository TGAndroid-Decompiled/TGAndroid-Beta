package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pe9 implements vmc {
    public final byte a;
    public final ue9 b;

    public pe9(ue9 ue9Var, byte b) {
        this.a = b;
        this.b = ue9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        ue9 ue9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = ue9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = si3.n(messagePeerVote.peer);
                    TLObject b2 = oj7.s1(ue9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    wz wzVar = new wz(ue9Var, n, (byte) 5);
                    int i3 = re9.b;
                    kic M = kic.M(re9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = wzVar;
                    arrayList.add(M);
                }
                if (!ue9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = se9.b;
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        return;
                    }
                    int i5 = te9.b;
                    arrayList.add(kic.M(te9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = ue9Var.a;
                ue9Var.i = false;
                if (tL_messages_votesList != null) {
                    oj7.s1(i6).k4(tL_messages_votesList.users, false);
                    oj7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ue9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    ue9Var.h = z;
                    ue9Var.j.addAll(tL_messages_votesList.votes);
                    ue9Var.e.run();
                    return;
                }
                ue9Var.g = null;
                ue9Var.h = true;
                return;
        }
    }
}
