package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class hv7 implements rfc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final ru7 g;
    public final Context h;
    public final long i;
    public final wqb j;
    public final qua k;
    public final d41 l;
    public final rua m;
    public final sua n;
    public final long o;

    public hv7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, ru7 ru7Var, Context context, long j2, wqb wqbVar, qua quaVar, d41 d41Var, rua ruaVar, sua suaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = ru7Var;
        this.h = context;
        this.i = j2;
        this.j = wqbVar;
        this.k = quaVar;
        this.l = d41Var;
        this.m = ruaVar;
        this.n = suaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final rfc rfcVar = (rfc) obj;
        final long j = this.f;
        final ru7 ru7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final wqb wqbVar = this.j;
        final qua quaVar = this.k;
        final d41 d41Var = this.l;
        final rua ruaVar = this.m;
        final sua suaVar = this.n;
        final long j3 = this.o;
        nv7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new kfc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                t45 t45Var = (t45) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                rfc rfcVar2 = rfcVar;
                if (t45Var != null && t45Var.b == j) {
                    rfcVar2.a(t45Var);
                    return;
                }
                rfcVar2.a(null);
                ru7 ru7Var2 = ru7Var;
                Context context2 = context;
                int i2 = i;
                wqb wqbVar2 = wqbVar;
                if (t45Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    nv7.w(context2, i2, wqbVar2, ru7Var2.j(), tL_error, j3);
                    return;
                }
                ru7Var2.dismiss();
                String M0 = nd6.M0(2131749355, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                nv7.v(tL_starGiftUnique2, M0);
                nv7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, wqbVar2, quaVar, d41Var, ruaVar, suaVar);
            }
        });
    }
}
