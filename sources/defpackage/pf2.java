package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pf2 implements zd2 {
    public final TLObject a;
    public final ig2 b;

    public pf2(ig2 ig2Var, TLObject tLObject) {
        this.b = ig2Var;
        this.a = tLObject;
    }

    @Override
    public final void a(s8d s8dVar) {
        this.b.D0(s8dVar);
    }

    @Override
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = jqbVar;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.M0(channelParticipant, jqbVar, tL_chatBannedRights);
        }
    }
}
