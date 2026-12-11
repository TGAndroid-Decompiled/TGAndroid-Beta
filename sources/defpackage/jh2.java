package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jh2 implements lf2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final zh2 d;

    public jh2(zh2 zh2Var, TLObject tLObject, long j, boolean z) {
        this.d = zh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.x0(user);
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
        zh2 zh2Var = this.d;
        sh2 sh2Var = zh2Var.m1;
        if (sh2Var != null) {
            long j = this.b;
            if (i == 1) {
                sh2Var.b(j);
            } else {
                sh2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            zh2Var.removeSelfFromStack();
        }
    }
}
