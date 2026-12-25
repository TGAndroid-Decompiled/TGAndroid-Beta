package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ekb extends bi2 {
    public final boolean[] g1;
    public final mkb h1;
    public final gkb i1;

    public ekb(gkb gkbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, mkb mkbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = gkbVar;
        this.g1 = zArr;
        this.h1 = mkbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            mkb mkbVar = this.h1;
            if (b61.a(mkbVar)) {
                b61.C(this.i1.a.first_name, mkbVar).j();
            }
        }
    }
}
