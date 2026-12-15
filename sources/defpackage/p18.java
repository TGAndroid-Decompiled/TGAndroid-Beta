package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p18 implements xmc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final u08 g;
    public final Context h;
    public final long i;
    public final yxb j;
    public final n1b k;
    public final m41 l;
    public final o1b m;
    public final p1b n;
    public final long o;

    public p18(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, u08 u08Var, Context context, long j2, yxb yxbVar, n1b n1bVar, m41 m41Var, o1b o1bVar, p1b p1bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = u08Var;
        this.h = context;
        this.i = j2;
        this.j = yxbVar;
        this.k = n1bVar;
        this.l = m41Var;
        this.m = o1bVar;
        this.n = p1bVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        long j = this.f;
        u08 u08Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        v18.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new e18(j, (xmc) obj, u08Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
