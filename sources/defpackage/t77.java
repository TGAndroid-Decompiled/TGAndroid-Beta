package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class t77 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final uo6 e;
    public final mj7 f;
    public final x77 h;

    public t77(x77 x77Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, uo6 uo6Var, mj7 mj7Var) {
        this.h = x77Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = uo6Var;
        this.f = mj7Var;
    }

    @Override
    public final void run() {
        x77 x77Var = this.h;
        if (x77Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = mj7.i1(this.a);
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
        int i2 = x77Var.j0 + 1;
        x77Var.j0 = i2;
        x77Var.k0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(tL_channels_getParticipants, new nv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
