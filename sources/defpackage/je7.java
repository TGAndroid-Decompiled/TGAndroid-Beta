package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
public final class je7 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final jv6 e;
    public final cq7 f;
    public final ne7 h;

    public je7(ne7 ne7Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, jv6 jv6Var, cq7 cq7Var) {
        this.h = ne7Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = jv6Var;
        this.f = cq7Var;
    }

    @Override
    public final void run() {
        ne7 ne7Var = this.h;
        if (ne7Var.I != this) {
            return;
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = cq7.k1(this.a);
        tLMethod_channels_getParticipants.limit = 20;
        tLMethod_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tLMethod_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = ne7Var.m0 + 1;
        ne7Var.m0 = i2;
        ne7Var.n0 = ConnectionsManager.getInstance(ne7Var.f).sendRequest(tLMethod_channels_getParticipants, new zw0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
