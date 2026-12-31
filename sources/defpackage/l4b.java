package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l4b extends ce2 {
    public final boolean[] g1;
    public final t4b h1;
    public final n4b i1;

    public l4b(n4b n4bVar, long j, long j2, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, t4b t4bVar) {
        super(j, j2, jqbVar, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = n4bVar;
        this.g1 = zArr;
        this.h1 = t4bVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            t4b t4bVar = this.h1;
            if (j41.a(t4bVar)) {
                j41.C(this.i1.a.first_name, t4bVar).j();
            }
        }
    }
}
