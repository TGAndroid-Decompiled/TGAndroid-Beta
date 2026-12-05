package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t8b extends gf2 {
    public final boolean[] d1;
    public final c9b e1;
    public final v8b f1;

    public t8b(v8b v8bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, c9b c9bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = v8bVar;
        this.d1 = zArr;
        this.e1 = c9bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            c9b c9bVar = this.e1;
            if (c41.a(c9bVar)) {
                c41.C(this.f1.a.first_name, c9bVar).j();
            }
        }
    }
}
