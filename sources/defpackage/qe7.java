package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class qe7 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final fv6 e;
    public final kq7 f;
    public final ue7 h;

    public qe7(ue7 ue7Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, fv6 fv6Var, kq7 kq7Var) {
        this.h = ue7Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = fv6Var;
        this.f = kq7Var;
    }

    @Override
    public final void run() {
        ue7 ue7Var = this.h;
        if (ue7Var.I != this) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = kq7.k1(this.a);
        tLMethod.limit = 20;
        tLMethod.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tLMethod.filter = tL_channelParticipantsMentions;
        int i2 = ue7Var.m0 + 1;
        ue7Var.m0 = i2;
        ue7Var.n0 = ConnectionsManager.getInstance(ue7Var.f).sendRequest(tLMethod, new vw0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
