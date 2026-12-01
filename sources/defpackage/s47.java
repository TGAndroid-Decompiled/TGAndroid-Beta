package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class s47 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final gl6 e;
    public final fg7 f;
    public final w47 h;

    public s47(w47 w47Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, gl6 gl6Var, fg7 fg7Var) {
        this.h = w47Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = gl6Var;
        this.f = fg7Var;
    }

    @Override
    public final void run() {
        w47 w47Var = this.h;
        if (w47Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = fg7.i1(this.a);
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
        int i2 = w47Var.j0 + 1;
        w47Var.j0 = i2;
        w47Var.k0 = ConnectionsManager.getInstance(w47Var.f).sendRequest(tL_channels_getParticipants, new qu0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
