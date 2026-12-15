package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class s18 implements cnc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final x08 g;
    public final Context h;
    public final long i;
    public final cyb j;
    public final q1b k;
    public final m41 l;
    public final r1b m;
    public final s1b n;
    public final long o;

    public s18(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, x08 x08Var, Context context, long j2, cyb cybVar, q1b q1bVar, m41 m41Var, r1b r1bVar, s1b s1bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = x08Var;
        this.h = context;
        this.i = j2;
        this.j = cybVar;
        this.k = q1bVar;
        this.l = m41Var;
        this.m = r1bVar;
        this.n = s1bVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        long j = this.f;
        x08 x08Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        y18.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new h18(j, (cnc) obj, x08Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
