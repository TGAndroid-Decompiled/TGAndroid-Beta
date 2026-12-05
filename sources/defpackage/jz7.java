package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jz7 implements fkc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final ty7 g;
    public final Context h;
    public final long i;
    public final hvb j;
    public final bza k;
    public final c41 l;
    public final cza m;
    public final dza n;
    public final long o;

    public jz7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, ty7 ty7Var, Context context, long j2, hvb hvbVar, bza bzaVar, c41 c41Var, cza czaVar, dza dzaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = ty7Var;
        this.h = context;
        this.i = j2;
        this.j = hvbVar;
        this.k = bzaVar;
        this.l = c41Var;
        this.m = czaVar;
        this.n = dzaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final fkc fkcVar = (fkc) obj;
        final long j = this.f;
        final ty7 ty7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final hvb hvbVar = this.j;
        final bza bzaVar = this.k;
        final c41 c41Var = this.l;
        final cza czaVar = this.m;
        final dza dzaVar = this.n;
        final long j3 = this.o;
        pz7.s(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new yjc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                t65 t65Var = (t65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                fkc fkcVar2 = fkcVar;
                if (t65Var != null && t65Var.b == j) {
                    fkcVar2.a(t65Var);
                    return;
                }
                fkcVar2.a(null);
                ty7 ty7Var2 = ty7Var;
                Context context2 = context;
                int i2 = i;
                hvb hvbVar2 = hvbVar;
                if (t65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    pz7.x(context2, i2, hvbVar2, ty7Var2.j(), tL_error, j3);
                    return;
                }
                ty7Var2.dismiss();
                String M0 = ag6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                pz7.w(tL_starGiftUnique2, M0);
                pz7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, hvbVar2, bzaVar, c41Var, czaVar, dzaVar);
            }
        });
    }
}
