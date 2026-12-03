package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ch2 implements ef2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final sh2 d;

    public ch2(sh2 sh2Var, TLObject tLObject, long j, boolean z) {
        this.d = sh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.w0(user);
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
        sh2 sh2Var = this.d;
        lh2 lh2Var = sh2Var.m1;
        if (lh2Var != null) {
            long j = this.b;
            if (i == 1) {
                lh2Var.b(j);
            } else {
                lh2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            sh2Var.removeSelfFromStack();
        }
    }
}
