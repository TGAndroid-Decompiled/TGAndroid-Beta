package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qz7 implements mkc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final az7 g;
    public final Context h;
    public final long i;
    public final nvb j;
    public final kza k;
    public final h41 l;
    public final lza m;
    public final mza n;
    public final long o;

    public qz7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, az7 az7Var, Context context, long j2, nvb nvbVar, kza kzaVar, h41 h41Var, lza lzaVar, mza mzaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = az7Var;
        this.h = context;
        this.i = j2;
        this.j = nvbVar;
        this.k = kzaVar;
        this.l = h41Var;
        this.m = lzaVar;
        this.n = mzaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final mkc mkcVar = (mkc) obj;
        final long j = this.f;
        final az7 az7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final nvb nvbVar = this.j;
        final kza kzaVar = this.k;
        final h41 h41Var = this.l;
        final lza lzaVar = this.m;
        final mza mzaVar = this.n;
        final long j3 = this.o;
        wz7.s(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new fkc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                z65 z65Var = (z65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                mkc mkcVar2 = mkcVar;
                if (z65Var != null && z65Var.b == j) {
                    mkcVar2.a(z65Var);
                    return;
                }
                mkcVar2.a(null);
                az7 az7Var2 = az7Var;
                Context context2 = context;
                int i2 = i;
                nvb nvbVar2 = nvbVar;
                if (z65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    wz7.x(context2, i2, nvbVar2, az7Var2.j(), tL_error, j3);
                    return;
                }
                az7Var2.dismiss();
                String M0 = fg6.M0(2131749380, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                wz7.w(tL_starGiftUnique2, M0);
                wz7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, nvbVar2, kzaVar, h41Var, lzaVar, mzaVar);
            }
        });
    }
}
