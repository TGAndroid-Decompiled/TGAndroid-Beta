package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class uza implements d8f {
    public final c3b a;
    public final f35 b;
    public final vk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public uza(c3b c3bVar, f35 f35Var, vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = c3bVar;
        this.b = f35Var;
        this.c = vkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        afd afdVar = (afd) obj;
        final c3b c3bVar = this.a;
        c3bVar.e2.setLoading(false);
        final f35 f35Var = this.b;
        if (f35Var != null) {
            f35Var.A0(false);
        }
        if (afdVar == null) {
            return;
        }
        f2b f2bVar = new f2b(this.c, afdVar);
        Context context = c3bVar.getContext();
        wie wieVar = c3bVar.K0;
        int i = c3bVar.a;
        String r1 = c3bVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        h2b h2bVar = new h2b(context, wieVar, tL_starGiftUnique, f2bVar, i, j, r1, false, new w7f() {
            @Override
            public final void a(Object obj2, Object obj3) {
                f2b f2bVar2 = (f2b) obj2;
                d21 d21Var = (d21) obj3;
                d21Var.d();
                c3b c3bVar2 = c3b.this;
                o5b u = o5b.u(c3bVar2.a, f2bVar2.a);
                afd afdVar2 = f2bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(afdVar2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new tb8(c3bVar2, d21Var, tL_starGiftUnique2, j2, f35Var, (byte) 1));
            }
        });
        h2bVar.p = tL_textWithEntities;
        h2bVar.q = z;
        if (d28.g(c3bVar.a, tL_starGiftUnique, j)) {
            h2bVar.k = new mu0(c3bVar, tL_starGiftUnique, j, tL_textWithEntities, z, f35Var, (byte) 7);
        }
        h2bVar.b();
    }
}
