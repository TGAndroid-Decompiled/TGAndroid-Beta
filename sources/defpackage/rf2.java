package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rf2 extends ce2 {
    public final boolean[] g1;
    public final long h1;
    public final ig2 i1;

    public rf2(ig2 ig2Var, long j, long j2, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, jqbVar, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = ig2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ig2 ig2Var = this.i1;
            if (j41.a(ig2Var)) {
                long j = this.h1;
                if (j > 0) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        j41.C(b2.first_name, ig2Var).j();
                        return;
                    }
                    return;
                }
                iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    j41.C(O0.title, ig2Var).j();
                }
            }
        }
    }
}
