package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ld7 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final cu6 e;
    public final ep7 f;
    public final pd7 h;

    public ld7(pd7 pd7Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, cu6 cu6Var, ep7 ep7Var) {
        this.h = pd7Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = cu6Var;
        this.f = ep7Var;
    }

    @Override
    public final void run() {
        pd7 pd7Var = this.h;
        if (pd7Var.I != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ep7.i1(this.a);
        tL_channels_getParticipants.limit = 20;
        tL_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tL_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = pd7Var.m0 + 1;
        pd7Var.m0 = i2;
        pd7Var.n0 = ConnectionsManager.getInstance(pd7Var.f).sendRequest(tL_channels_getParticipants, new bw0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
