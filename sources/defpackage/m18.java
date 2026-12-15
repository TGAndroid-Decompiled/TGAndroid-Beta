package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m18 implements qmc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final r08 g;
    public final Context h;
    public final long i;
    public final rxb j;
    public final k1b k;
    public final m41 l;
    public final l1b m;
    public final m1b n;
    public final long o;

    public m18(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, r08 r08Var, Context context, long j2, rxb rxbVar, k1b k1bVar, m41 m41Var, l1b l1bVar, m1b m1bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = r08Var;
        this.h = context;
        this.i = j2;
        this.j = rxbVar;
        this.k = k1bVar;
        this.l = m41Var;
        this.m = l1bVar;
        this.n = m1bVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        long j = this.f;
        r08 r08Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        s18.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new b18(j, (qmc) obj, r08Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
