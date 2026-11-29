package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l37 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final zj6 e;
    public final ye7 f;
    public final p37 h;

    public l37(p37 p37Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, zj6 zj6Var, ye7 ye7Var) {
        this.h = p37Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = zj6Var;
        this.f = ye7Var;
    }

    @Override
    public final void run() {
        p37 p37Var = this.h;
        if (p37Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ye7.j1(this.a);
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
        int i2 = p37Var.j0 + 1;
        p37Var.j0 = i2;
        p37Var.k0 = ConnectionsManager.getInstance(p37Var.f).sendRequest(tL_channels_getParticipants, new ev0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
