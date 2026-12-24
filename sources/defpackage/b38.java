package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class b38 implements vpc {
    public final byte a = 0;
    public final cqc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final k0c g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final j41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public b38(cqc cqcVar, long j, long j2, Context context, int i, k0c k0cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j41 j41Var, Runnable runnable, Runnable runnable2, j69 j69Var, f3b f3bVar) {
        this.b = cqcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = k0cVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = j41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = j69Var;
        this.p = f3bVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                k28 k28Var = (k28) obj5;
                l3b l3bVar = (l3b) obj4;
                m3b m3bVar = (m3b) runnable;
                n3b n3bVar = (n3b) obj3;
                h95 h95Var = (h95) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cqc cqcVar = this.b;
                if (h95Var != null && h95Var.b == j) {
                    cqcVar.a(h95Var);
                    return;
                }
                cqcVar.a(null);
                Context context = this.e;
                int i = this.f;
                k0c k0cVar = this.g;
                if (h95Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    l38.y(context, i, k0cVar, k28Var.j(), tL_error, this.i);
                    return;
                }
                k28Var.dismiss();
                String M0 = wi6.M0(2131749317, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                l38.x(tL_starGiftUnique, M0, null);
                l38.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, k0cVar, l3bVar, this.l, m3bVar, n3bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                j69 j69Var = (j69) runnable;
                f3b f3bVar = (f3b) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                cqc cqcVar2 = this.b;
                cqcVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                k0c k0cVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    z28 z28Var = new z28(context2, i3, this.h, this.i, this.j, this.k, k0cVar2, cqcVar2, this.l, runnable2, runnable3, j69Var, f3bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, context2);
                    String M02 = wi6.M0(2131749195, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.W2(wi6.a0(null, null, 2131749196, wi6.a0(null, null, 2131749513, c.u(longValue, false))));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(wi6.M0(2131746337, null), new yu0(longValue, cqcVar2, i3, j2, z28Var));
                    alertDialog$Builder.o();
                    return;
                }
                k28.U0(context2, i3, k0cVar2, j2, 2131749505);
                return;
        }
    }

    public b38(long j, cqc cqcVar, k28 k28Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, k0c k0cVar, l3b l3bVar, j41 j41Var, m3b m3bVar, n3b n3bVar, long j3) {
        this.c = j;
        this.b = cqcVar;
        this.m = k28Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = k0cVar;
        this.n = l3bVar;
        this.l = j41Var;
        this.o = m3bVar;
        this.p = n3bVar;
        this.i = j3;
    }
}
