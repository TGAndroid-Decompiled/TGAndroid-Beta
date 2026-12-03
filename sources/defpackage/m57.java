package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class m57 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final bm6 e;
    public final ah7 f;
    public final q57 h;

    public m57(q57 q57Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, bm6 bm6Var, ah7 ah7Var) {
        this.h = q57Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = bm6Var;
        this.f = ah7Var;
    }

    @Override
    public final void run() {
        q57 q57Var = this.h;
        if (q57Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ah7.i1(this.a);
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
        int i2 = q57Var.j0 + 1;
        q57Var.j0 = i2;
        q57Var.k0 = ConnectionsManager.getInstance(q57Var.f).sendRequest(tL_channels_getParticipants, new dv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
