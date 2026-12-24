package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gdb extends xf2 {
    public final boolean[] d1;
    public final pdb e1;
    public final idb f1;

    public gdb(idb idbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, pdb pdbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = idbVar;
        this.d1 = zArr;
        this.e1 = pdbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            pdb pdbVar = this.e1;
            if (j41.a(pdbVar)) {
                j41.C(this.f1.a.first_name, pdbVar).j();
            }
        }
    }
}
