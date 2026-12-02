package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g7b extends gf2 {
    public final boolean[] d1;
    public final p7b e1;
    public final i7b f1;

    public g7b(i7b i7bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, p7b p7bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = i7bVar;
        this.d1 = zArr;
        this.e1 = p7bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            p7b p7bVar = this.e1;
            if (b41.a(p7bVar)) {
                b41.C(this.f1.a.first_name, p7bVar).j();
            }
        }
    }
}
