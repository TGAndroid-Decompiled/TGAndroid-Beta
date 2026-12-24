package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kg9 implements vpc {
    public final byte a;
    public final pg9 b;

    public kg9(pg9 pg9Var, byte b) {
        this.a = b;
        this.b = pg9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        pg9 pg9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = pg9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = qi3.n(messagePeerVote.peer);
                    TLObject d2 = pk7.u1(pg9Var.a).d2(n);
                    int i2 = messagePeerVote.date;
                    xz xzVar = new xz(pg9Var, n, (byte) 5);
                    int i3 = mg9.b;
                    ykc M = ykc.M(mg9.class);
                    M.H = d2;
                    M.C = n;
                    M.A = i2;
                    M.E = xzVar;
                    arrayList.add(M);
                }
                if (!pg9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = ng9.b;
                        arrayList.add(ykc.M(ng9.class));
                        arrayList.add(ykc.M(ng9.class));
                        arrayList.add(ykc.M(ng9.class));
                        arrayList.add(ykc.M(ng9.class));
                        arrayList.add(ykc.M(ng9.class));
                        return;
                    }
                    int i5 = og9.b;
                    arrayList.add(ykc.M(og9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = pg9Var.a;
                pg9Var.i = false;
                if (tL_messages_votesList != null) {
                    pk7.u1(i6).m4(tL_messages_votesList.users, false);
                    pk7.u1(i6).f4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    pg9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    pg9Var.h = z;
                    pg9Var.j.addAll(tL_messages_votesList.votes);
                    pg9Var.e.run();
                    return;
                }
                pg9Var.g = null;
                pg9Var.h = true;
                return;
        }
    }
}
