package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class t37 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final ik6 e;
    public final ef7 f;
    public final x37 h;

    public t37(x37 x37Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, ik6 ik6Var, ef7 ef7Var) {
        this.h = x37Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = ik6Var;
        this.f = ef7Var;
    }

    @Override
    public final void run() {
        x37 x37Var = this.h;
        if (x37Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ef7.i1(this.a);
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
        int i2 = x37Var.j0 + 1;
        x37Var.j0 = i2;
        x37Var.k0 = ConnectionsManager.getInstance(x37Var.f).sendRequest(tL_channels_getParticipants, new eu0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
