package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kl9 implements rvc {
    public final byte a;
    public final pl9 b;

    public kl9(pl9 pl9Var, byte b) {
        this.a = b;
        this.b = pl9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        pl9 pl9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = pl9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = gl3.n(messagePeerVote.peer);
                    TLObject b2 = ep7.s1(pl9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    c00 c00Var = new c00(pl9Var, n, (byte) 5);
                    int i3 = ml9.b;
                    zqc M = zqc.M(ml9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = c00Var;
                    arrayList.add(M);
                }
                if (!pl9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = nl9.b;
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        return;
                    }
                    int i5 = ol9.b;
                    arrayList.add(zqc.M(ol9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = pl9Var.a;
                pl9Var.i = false;
                if (tL_messages_votesList != null) {
                    ep7.s1(i6).k4(tL_messages_votesList.users, false);
                    ep7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    pl9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    pl9Var.h = z;
                    pl9Var.j.addAll(tL_messages_votesList.votes);
                    pl9Var.e.run();
                    return;
                }
                pl9Var.g = null;
                pl9Var.h = true;
                return;
        }
    }
}
