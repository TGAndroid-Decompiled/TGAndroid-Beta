package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v08 implements glc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final f08 g;
    public final Context h;
    public final long i;
    public final iwb j;
    public final g0b k;
    public final m41 l;
    public final h0b m;
    public final i0b n;
    public final long o;

    public v08(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, f08 f08Var, Context context, long j2, iwb iwbVar, g0b g0bVar, m41 m41Var, h0b h0bVar, i0b i0bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = f08Var;
        this.h = context;
        this.i = j2;
        this.j = iwbVar;
        this.k = g0bVar;
        this.l = m41Var;
        this.m = h0bVar;
        this.n = i0bVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final glc glcVar = (glc) obj;
        final long j = this.f;
        final f08 f08Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final iwb iwbVar = this.j;
        final g0b g0bVar = this.k;
        final m41 m41Var = this.l;
        final h0b h0bVar = this.m;
        final i0b i0bVar = this.n;
        final long j3 = this.o;
        b18.s(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new zkc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                f85 f85Var = (f85) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                glc glcVar2 = glcVar;
                if (f85Var != null && f85Var.b == j) {
                    glcVar2.a(f85Var);
                    return;
                }
                glcVar2.a(null);
                f08 f08Var2 = f08Var;
                Context context2 = context;
                int i2 = i;
                iwb iwbVar2 = iwbVar;
                if (f85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    b18.x(context2, i2, iwbVar2, f08Var2.j(), tL_error, j3);
                    return;
                }
                f08Var2.dismiss();
                String M0 = kh6.M0(2131749371, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                b18.w(tL_starGiftUnique2, M0);
                b18.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, iwbVar2, g0bVar, m41Var, h0bVar, i0bVar);
            }
        });
    }
}
