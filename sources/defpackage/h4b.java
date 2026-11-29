package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h4b extends we2 {
    public final boolean[] d1;
    public final q4b e1;
    public final j4b f1;

    public h4b(j4b j4bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, q4b q4bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = j4bVar;
        this.d1 = zArr;
        this.e1 = q4bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            q4b q4bVar = this.e1;
            if (d41.a(q4bVar)) {
                d41.C(this.f1.a.first_name, q4bVar).j();
            }
        }
    }
}
