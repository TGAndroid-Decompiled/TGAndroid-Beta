package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ay7 implements qic {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final kx7 g;
    public final Context h;
    public final long i;
    public final stb j;
    public final nxa k;
    public final b41 l;
    public final oxa m;
    public final pxa n;
    public final long o;

    public ay7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, kx7 kx7Var, Context context, long j2, stb stbVar, nxa nxaVar, b41 b41Var, oxa oxaVar, pxa pxaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = kx7Var;
        this.h = context;
        this.i = j2;
        this.j = stbVar;
        this.k = nxaVar;
        this.l = b41Var;
        this.m = oxaVar;
        this.n = pxaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final qic qicVar = (qic) obj;
        final long j = this.f;
        final kx7 kx7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final stb stbVar = this.j;
        final nxa nxaVar = this.k;
        final b41 b41Var = this.l;
        final oxa oxaVar = this.m;
        final pxa pxaVar = this.n;
        final long j3 = this.o;
        gy7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new jic() {
            @Override
            public final void a(Object obj2, Object obj3) {
                k65 k65Var = (k65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                qic qicVar2 = qicVar;
                if (k65Var != null && k65Var.b == j) {
                    qicVar2.a(k65Var);
                    return;
                }
                qicVar2.a(null);
                kx7 kx7Var2 = kx7Var;
                Context context2 = context;
                int i2 = i;
                stb stbVar2 = stbVar;
                if (k65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    gy7.w(context2, i2, stbVar2, kx7Var2.j(), tL_error, j3);
                    return;
                }
                kx7Var2.dismiss();
                String M0 = pf6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                gy7.v(tL_starGiftUnique2, M0);
                gy7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, stbVar2, nxaVar, b41Var, oxaVar, pxaVar);
            }
        });
    }
}
