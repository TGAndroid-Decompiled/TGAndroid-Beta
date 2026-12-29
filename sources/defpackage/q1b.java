package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q1b implements ubf {
    public final v4b a;
    public final g35 b;
    public final vk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public q1b(v4b v4bVar, g35 g35Var, vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = v4bVar;
        this.b = g35Var;
        this.c = vkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        uhd uhdVar = (uhd) obj;
        final v4b v4bVar = this.a;
        v4bVar.e2.setLoading(false);
        final g35 g35Var = this.b;
        if (g35Var != null) {
            g35Var.A0(false);
        }
        if (uhdVar == null) {
            return;
        }
        y3b y3bVar = new y3b(this.c, uhdVar);
        Context context = v4bVar.getContext();
        ule uleVar = v4bVar.K0;
        int i = v4bVar.a;
        String r1 = v4bVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        a4b a4bVar = new a4b(context, uleVar, tL_starGiftUnique, y3bVar, i, j, r1, false, new nbf() {
            @Override
            public final void a(Object obj2, Object obj3) {
                y3b y3bVar2 = (y3b) obj2;
                e21 e21Var = (e21) obj3;
                e21Var.d();
                v4b v4bVar2 = v4b.this;
                h7b u = h7b.u(v4bVar2.a, y3bVar2.a);
                uhd uhdVar2 = y3bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(uhdVar2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new nd8(v4bVar2, e21Var, tL_starGiftUnique2, j2, g35Var, (byte) 1));
            }
        });
        a4bVar.p = tL_textWithEntities;
        a4bVar.q = z;
        if (v38.g(v4bVar.a, tL_starGiftUnique, j)) {
            a4bVar.k = new mu0(v4bVar, tL_starGiftUnique, j, tL_textWithEntities, z, g35Var, (byte) 7);
        }
        a4bVar.b();
    }
}
