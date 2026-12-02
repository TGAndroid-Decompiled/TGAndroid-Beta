package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l57 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final am6 e;
    public final zg7 f;
    public final p57 h;

    public l57(p57 p57Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, am6 am6Var, zg7 zg7Var) {
        this.h = p57Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = am6Var;
        this.f = zg7Var;
    }

    @Override
    public final void run() {
        p57 p57Var = this.h;
        if (p57Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = zg7.i1(this.a);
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
        int i2 = p57Var.j0 + 1;
        p57Var.j0 = i2;
        p57Var.k0 = ConnectionsManager.getInstance(p57Var.f).sendRequest(tL_channels_getParticipants, new cv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
