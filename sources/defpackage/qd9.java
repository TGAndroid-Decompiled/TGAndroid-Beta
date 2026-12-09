package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qd9 implements zkc {
    public final byte a;
    public final vd9 b;

    public qd9(vd9 vd9Var, byte b) {
        this.a = b;
        this.b = vd9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        vd9 vd9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                arrayList.clear();
                ArrayList arrayList2 = vd9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = gi3.n(messagePeerVote.peer);
                    TLObject b2 = xi7.s1(vd9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    wz wzVar = new wz(vd9Var, n, (byte) 5);
                    int i3 = sd9.b;
                    sgc L = sgc.L(sd9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = wzVar;
                    arrayList.add(L);
                }
                if (!vd9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = td9.b;
                        arrayList.add(sgc.L(td9.class));
                        arrayList.add(sgc.L(td9.class));
                        arrayList.add(sgc.L(td9.class));
                        arrayList.add(sgc.L(td9.class));
                        arrayList.add(sgc.L(td9.class));
                        return;
                    }
                    int i5 = ud9.b;
                    arrayList.add(sgc.L(ud9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = vd9Var.a;
                vd9Var.i = false;
                if (tL_messages_votesList != null) {
                    xi7.s1(i6).k4(tL_messages_votesList.users, false);
                    xi7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    vd9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    vd9Var.h = z;
                    vd9Var.j.addAll(tL_messages_votesList.votes);
                    vd9Var.e.run();
                    return;
                }
                vd9Var.g = null;
                vd9Var.h = true;
                return;
        }
    }
}
