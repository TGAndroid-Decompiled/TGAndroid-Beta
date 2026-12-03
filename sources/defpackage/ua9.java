package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ua9 implements iic {
    public final byte a;
    public final za9 b;

    public ua9(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        za9 za9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = za9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = uh3.n(messagePeerVote.peer);
                    TLObject b2 = yg7.s1(za9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    kz kzVar = new kz(za9Var, n, (byte) 5);
                    int i3 = wa9.b;
                    bec L = bec.L(wa9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = kzVar;
                    arrayList.add(L);
                }
                if (!za9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = xa9.b;
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        return;
                    }
                    int i5 = ya9.b;
                    arrayList.add(bec.L(ya9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = za9Var.a;
                za9Var.i = false;
                if (tL_messages_votesList != null) {
                    yg7.s1(i6).i4(tL_messages_votesList.users, false);
                    yg7.s1(i6).b4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    za9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    za9Var.h = z;
                    za9Var.j.addAll(tL_messages_votesList.votes);
                    za9Var.e.run();
                    return;
                }
                za9Var.g = null;
                za9Var.h = true;
                return;
        }
    }
}
