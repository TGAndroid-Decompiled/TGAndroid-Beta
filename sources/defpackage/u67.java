package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class u67 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final vn6 e;
    public final li7 f;
    public final y67 h;

    public u67(y67 y67Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, vn6 vn6Var, li7 li7Var) {
        this.h = y67Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = vn6Var;
        this.f = li7Var;
    }

    @Override
    public final void run() {
        y67 y67Var = this.h;
        if (y67Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = li7.i1(this.a);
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
        int i2 = y67Var.j0 + 1;
        y67Var.j0 = i2;
        y67Var.k0 = ConnectionsManager.getInstance(y67Var.f).sendRequest(tL_channels_getParticipants, new nv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
