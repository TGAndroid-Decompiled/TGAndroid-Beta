package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class p77 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final ro6 e;
    public final ij7 f;
    public final t77 h;

    public p77(t77 t77Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, ro6 ro6Var, ij7 ij7Var) {
        this.h = t77Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = ro6Var;
        this.f = ij7Var;
    }

    @Override
    public final void run() {
        t77 t77Var = this.h;
        if (t77Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ij7.i1(this.a);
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
        int i2 = t77Var.j0 + 1;
        t77Var.j0 = i2;
        t77Var.k0 = ConnectionsManager.getInstance(t77Var.f).sendRequest(tL_channels_getParticipants, new nv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
