package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class da9 implements ohc {
    public final byte a;
    public final ia9 b;

    public da9(ia9 ia9Var, byte b) {
        this.a = b;
        this.b = ia9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        ia9 ia9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                arrayList.clear();
                ArrayList arrayList2 = ia9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = bh3.n(messagePeerVote.peer);
                    TLObject b2 = fg7.s1(ia9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    xy xyVar = new xy(ia9Var, n, (byte) 5);
                    int i3 = fa9.b;
                    hdc L = hdc.L(fa9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = xyVar;
                    arrayList.add(L);
                }
                if (!ia9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = ga9.b;
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        return;
                    }
                    int i5 = ha9.b;
                    arrayList.add(hdc.L(ha9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = ia9Var.a;
                ia9Var.i = false;
                if (tL_messages_votesList != null) {
                    fg7.s1(i6).j4(tL_messages_votesList.users, false);
                    fg7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ia9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    ia9Var.h = z;
                    ia9Var.j.addAll(tL_messages_votesList.votes);
                    ia9Var.e.run();
                    return;
                }
                ia9Var.g = null;
                ia9Var.h = true;
                return;
        }
    }
}
