package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class b18 implements jmc {
    public final byte a = 0;
    public final qmc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final rxb g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final m41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public b18(qmc qmcVar, long j, long j2, Context context, int i, rxb rxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, Runnable runnable, Runnable runnable2, f49 f49Var, i1b i1bVar) {
        this.b = qmcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = rxbVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = m41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = f49Var;
        this.p = i1bVar;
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
                r08 r08Var = (r08) obj5;
                k1b k1bVar = (k1b) obj4;
                l1b l1bVar = (l1b) runnable;
                m1b m1bVar = (m1b) obj3;
                u85 u85Var = (u85) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qmc qmcVar = this.b;
                if (u85Var != null && u85Var.b == j) {
                    qmcVar.a(u85Var);
                    return;
                }
                qmcVar.a(null);
                Context context = this.e;
                int i = this.f;
                rxb rxbVar = this.g;
                if (u85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    s18.y(context, i, rxbVar, r08Var.j(), tL_error, this.i);
                    return;
                }
                r08Var.dismiss();
                String M0 = fi6.M0(2131749354, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                s18.x(tL_starGiftUnique, M0, null);
                s18.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, rxbVar, k1bVar, this.l, l1bVar, m1bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                f49 f49Var = (f49) runnable;
                i1b i1bVar = (i1b) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                qmc qmcVar2 = this.b;
                qmcVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                rxb rxbVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    g18 g18Var = new g18(context2, i3, this.h, this.i, this.j, this.k, rxbVar2, qmcVar2, this.l, runnable2, runnable3, f49Var, i1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, context2);
                    String M02 = fi6.M0(2131749244, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(fi6.a0(null, null, 2131749245, fi6.a0(null, null, 2131749550, c.s(longValue, false))));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(fi6.M0(2131746387, null), new cv0(longValue, qmcVar2, i3, j2, g18Var));
                    alertDialog$Builder.o();
                    return;
                }
                r08.T0(context2, i3, rxbVar2, j2, 2131749542);
                return;
        }
    }

    public b18(long j, qmc qmcVar, r08 r08Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rxb rxbVar, k1b k1bVar, m41 m41Var, l1b l1bVar, m1b m1bVar, long j3) {
        this.c = j;
        this.b = qmcVar;
        this.m = r08Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = rxbVar;
        this.n = k1bVar;
        this.l = m41Var;
        this.o = l1bVar;
        this.p = m1bVar;
        this.i = j3;
    }
}
