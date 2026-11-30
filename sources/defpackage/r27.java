package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class r27 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final ej6 e;
    public final ce7 f;
    public final v27 h;

    public r27(v27 v27Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, ej6 ej6Var, ce7 ce7Var) {
        this.h = v27Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = ej6Var;
        this.f = ce7Var;
    }

    @Override
    public final void run() {
        v27 v27Var = this.h;
        if (v27Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ce7.i1(this.a);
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
        int i2 = v27Var.j0 + 1;
        v27Var.j0 = i2;
        v27Var.k0 = ConnectionsManager.getInstance(v27Var.f).sendRequest(tL_channels_getParticipants, new eu0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
