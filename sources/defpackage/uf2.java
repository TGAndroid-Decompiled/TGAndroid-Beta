package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uf2 implements vd2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final kg2 d;

    public uf2(kg2 kg2Var, TLObject tLObject, long j, boolean z) {
        this.d = kg2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.u0(user);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        kg2 kg2Var = this.d;
        dg2 dg2Var = kg2Var.m1;
        if (dg2Var != null) {
            long j = this.b;
            if (i == 1) {
                dg2Var.b(j);
            } else {
                dg2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            kg2Var.removeSelfFromStack();
        }
    }
}
