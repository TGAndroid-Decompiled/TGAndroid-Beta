package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f7b extends gf2 {
    public final boolean[] d1;
    public final o7b e1;
    public final h7b f1;

    public f7b(h7b h7bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, o7b o7bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = h7bVar;
        this.d1 = zArr;
        this.e1 = o7bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            o7b o7bVar = this.e1;
            if (b41.a(o7bVar)) {
                b41.C(this.f1.a.first_name, o7bVar).j();
            }
        }
    }
}
