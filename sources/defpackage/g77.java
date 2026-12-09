package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class g77 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final wn6 e;
    public final xi7 f;
    public final k77 h;

    public g77(k77 k77Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, wn6 wn6Var, xi7 xi7Var) {
        this.h = k77Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = wn6Var;
        this.f = xi7Var;
    }

    @Override
    public final void run() {
        k77 k77Var = this.h;
        if (k77Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = xi7.i1(this.a);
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
        int i2 = k77Var.j0 + 1;
        k77Var.j0 = i2;
        k77Var.k0 = ConnectionsManager.getInstance(k77Var.f).sendRequest(tL_channels_getParticipants, new nv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
