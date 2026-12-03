package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class k57 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final zl6 e;
    public final yg7 f;
    public final o57 h;

    public k57(o57 o57Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, zl6 zl6Var, yg7 yg7Var) {
        this.h = o57Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = zl6Var;
        this.f = yg7Var;
    }

    @Override
    public final void run() {
        o57 o57Var = this.h;
        if (o57Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = yg7.i1(this.a);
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
        int i2 = o57Var.j0 + 1;
        o57Var.j0 = i2;
        o57Var.k0 = ConnectionsManager.getInstance(o57Var.f).sendRequest(tL_channels_getParticipants, new cv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
