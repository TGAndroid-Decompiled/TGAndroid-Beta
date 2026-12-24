package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dlb extends di2 {
    public final boolean[] g1;
    public final llb h1;
    public final flb i1;

    public dlb(flb flbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, llb llbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = flbVar;
        this.g1 = zArr;
        this.h1 = llbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            llb llbVar = this.h1;
            if (d61.a(llbVar)) {
                d61.C(this.i1.a.first_name, llbVar).j();
            }
        }
    }
}
