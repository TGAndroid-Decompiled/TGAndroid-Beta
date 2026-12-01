package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ca9 implements lhc {
    public final byte a;
    public final ha9 b;

    public ca9(ha9 ha9Var, byte b) {
        this.a = b;
        this.b = ha9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        ha9 ha9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                arrayList.clear();
                ArrayList arrayList2 = ha9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = bh3.n(messagePeerVote.peer);
                    TLObject b2 = fg7.s1(ha9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    xy xyVar = new xy(ha9Var, n, (byte) 5);
                    int i3 = ea9.b;
                    fdc L = fdc.L(ea9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = xyVar;
                    arrayList.add(L);
                }
                if (!ha9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = fa9.b;
                        arrayList.add(fdc.L(fa9.class));
                        arrayList.add(fdc.L(fa9.class));
                        arrayList.add(fdc.L(fa9.class));
                        arrayList.add(fdc.L(fa9.class));
                        arrayList.add(fdc.L(fa9.class));
                        return;
                    }
                    int i5 = ga9.b;
                    arrayList.add(fdc.L(ga9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = ha9Var.a;
                ha9Var.i = false;
                if (tL_messages_votesList != null) {
                    fg7.s1(i6).j4(tL_messages_votesList.users, false);
                    fg7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ha9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    ha9Var.h = z;
                    ha9Var.j.addAll(tL_messages_votesList.votes);
                    ha9Var.e.run();
                    return;
                }
                ha9Var.g = null;
                ha9Var.h = true;
                return;
        }
    }
}
