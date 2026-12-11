package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l08 implements xkc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final sz7 g;
    public final Context h;
    public final long i;
    public final ewb j;
    public final zza k;
    public final m41 l;
    public final a0b m;
    public final b0b n;
    public final long o;

    public l08(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, sz7 sz7Var, Context context, long j2, ewb ewbVar, zza zzaVar, m41 m41Var, a0b a0bVar, b0b b0bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = sz7Var;
        this.h = context;
        this.i = j2;
        this.j = ewbVar;
        this.k = zzaVar;
        this.l = m41Var;
        this.m = a0bVar;
        this.n = b0bVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final xkc xkcVar = (xkc) obj;
        final long j = this.f;
        final sz7 sz7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final ewb ewbVar = this.j;
        final zza zzaVar = this.k;
        final m41 m41Var = this.l;
        final a0b a0bVar = this.m;
        final b0b b0bVar = this.n;
        final long j3 = this.o;
        q08.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new qkc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                e85 e85Var = (e85) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                xkc xkcVar2 = xkcVar;
                if (e85Var != null && e85Var.b == j) {
                    xkcVar2.a(e85Var);
                    return;
                }
                xkcVar2.a(null);
                sz7 sz7Var2 = sz7Var;
                Context context2 = context;
                int i2 = i;
                ewb ewbVar2 = ewbVar;
                if (e85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    q08.y(context2, i2, ewbVar2, sz7Var2.j(), tL_error, j3);
                    return;
                }
                sz7Var2.dismiss();
                String M0 = jh6.M0(2131749363, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                q08.x(tL_starGiftUnique2, M0);
                q08.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, ewbVar2, zzaVar, m41Var, a0bVar, b0bVar);
            }
        });
    }
}
