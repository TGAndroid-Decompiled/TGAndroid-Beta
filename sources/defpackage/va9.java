package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class va9 implements jic {
    public final byte a;
    public final ab9 b;

    public va9(ab9 ab9Var, byte b) {
        this.a = b;
        this.b = ab9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        ab9 ab9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = ab9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = uh3.n(messagePeerVote.peer);
                    TLObject b2 = zg7.s1(ab9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    kz kzVar = new kz(ab9Var, n, (byte) 5);
                    int i3 = xa9.b;
                    cec L = cec.L(xa9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = kzVar;
                    arrayList.add(L);
                }
                if (!ab9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = ya9.b;
                        arrayList.add(cec.L(ya9.class));
                        arrayList.add(cec.L(ya9.class));
                        arrayList.add(cec.L(ya9.class));
                        arrayList.add(cec.L(ya9.class));
                        arrayList.add(cec.L(ya9.class));
                        return;
                    }
                    int i5 = za9.b;
                    arrayList.add(cec.L(za9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = ab9Var.a;
                ab9Var.i = false;
                if (tL_messages_votesList != null) {
                    zg7.s1(i6).i4(tL_messages_votesList.users, false);
                    zg7.s1(i6).b4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ab9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    ab9Var.h = z;
                    ab9Var.j.addAll(tL_messages_votesList.votes);
                    ab9Var.e.run();
                    return;
                }
                ab9Var.g = null;
                ab9Var.h = true;
                return;
        }
    }
}
