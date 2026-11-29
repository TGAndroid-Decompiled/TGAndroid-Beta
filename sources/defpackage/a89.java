package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a89 implements kfc {
    public final byte a;
    public final f89 b;

    public a89(f89 f89Var, byte b) {
        this.a = b;
        this.b = f89Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        f89 f89Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = f89Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = fh3.n(messagePeerVote.peer);
                    TLObject c2 = ye7.t1(f89Var.a).c2(n);
                    int i2 = messagePeerVote.date;
                    lz lzVar = new lz(f89Var, n, (byte) 5);
                    int i3 = c89.b;
                    ebc K = ebc.K(c89.class);
                    K.H = c2;
                    K.C = n;
                    K.A = i2;
                    K.E = lzVar;
                    arrayList.add(K);
                }
                if (!f89Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = d89.b;
                        arrayList.add(ebc.K(d89.class));
                        arrayList.add(ebc.K(d89.class));
                        arrayList.add(ebc.K(d89.class));
                        arrayList.add(ebc.K(d89.class));
                        arrayList.add(ebc.K(d89.class));
                        return;
                    }
                    int i5 = e89.b;
                    arrayList.add(ebc.K(e89.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = f89Var.a;
                f89Var.i = false;
                if (tL_messages_votesList != null) {
                    ye7.t1(i6).k4(tL_messages_votesList.users, false);
                    ye7.t1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    f89Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    f89Var.h = z;
                    f89Var.j.addAll(tL_messages_votesList.votes);
                    f89Var.e.run();
                    return;
                }
                f89Var.g = null;
                f89Var.h = true;
                return;
        }
    }
}
