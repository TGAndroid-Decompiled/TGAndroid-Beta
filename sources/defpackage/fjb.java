package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fjb extends ah2 {
    public final boolean[] g1;
    public final njb h1;
    public final hjb i1;

    public fjb(hjb hjbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, njb njbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = hjbVar;
        this.g1 = zArr;
        this.h1 = njbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            njb njbVar = this.h1;
            if (d51.a(njbVar)) {
                d51.C(this.i1.a.first_name, njbVar).j();
            }
        }
    }
}
