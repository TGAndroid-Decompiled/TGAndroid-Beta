package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eh2 extends mf2 {
    public final boolean[] g1;
    public final long h1;
    public final vh2 i1;

    public eh2(vh2 vh2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = vh2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            vh2 vh2Var = this.i1;
            if (v41.a(vh2Var)) {
                long j = this.h1;
                if (j > 0) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        v41.C(b2.first_name, vh2Var).j();
                        return;
                    }
                    return;
                }
                bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    v41.C(O0.title, vh2Var).j();
                }
            }
        }
    }
}
