package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d88 implements yvc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final i78 g;
    public final Context h;
    public final long i;
    public final f6c j;
    public final i9b k;
    public final d51 l;
    public final j9b m;
    public final k9b n;
    public final long o;

    public d88(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, i78 i78Var, Context context, long j2, f6c f6cVar, i9b i9bVar, d51 d51Var, j9b j9bVar, k9b k9bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = i78Var;
        this.h = context;
        this.i = j2;
        this.j = f6cVar;
        this.k = i9bVar;
        this.l = d51Var;
        this.m = j9bVar;
        this.n = k9bVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        long j = this.f;
        i78 i78Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        j88.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new s78(j, (yvc) obj, i78Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
