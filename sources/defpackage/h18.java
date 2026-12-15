package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class h18 implements vmc {
    public final byte a = 0;
    public final cnc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final cyb g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final m41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public h18(cnc cncVar, long j, long j2, Context context, int i, cyb cybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, o1b o1bVar) {
        this.b = cncVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = cybVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = m41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = j49Var;
        this.p = o1bVar;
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
                x08 x08Var = (x08) obj5;
                q1b q1bVar = (q1b) obj4;
                r1b r1bVar = (r1b) runnable;
                s1b s1bVar = (s1b) obj3;
                z85 z85Var = (z85) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cnc cncVar = this.b;
                if (z85Var != null && z85Var.b == j) {
                    cncVar.a(z85Var);
                    return;
                }
                cncVar.a(null);
                Context context = this.e;
                int i = this.f;
                cyb cybVar = this.g;
                if (z85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    y18.y(context, i, cybVar, x08Var.j(), tL_error, this.i);
                    return;
                }
                x08Var.dismiss();
                String M0 = ki6.M0(2131749354, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                y18.x(tL_starGiftUnique, M0, null);
                y18.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, cybVar, q1bVar, this.l, r1bVar, s1bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                j49 j49Var = (j49) runnable;
                o1b o1bVar = (o1b) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                cnc cncVar2 = this.b;
                cncVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                cyb cybVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    m18 m18Var = new m18(context2, i3, this.h, this.i, this.j, this.k, cybVar2, cncVar2, this.l, runnable2, runnable3, j49Var, o1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar2, context2);
                    String M02 = ki6.M0(2131749244, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(ki6.a0(null, null, 2131749245, ki6.a0(null, null, 2131749550, c.s(longValue, false))));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    alertDialog$Builder.j(ki6.M0(2131746387, null), new cv0(longValue, cncVar2, i3, j2, m18Var));
                    alertDialog$Builder.o();
                    return;
                }
                x08.T0(context2, i3, cybVar2, j2, 2131749542);
                return;
        }
    }

    public h18(long j, cnc cncVar, x08 x08Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, cyb cybVar, q1b q1bVar, m41 m41Var, r1b r1bVar, s1b s1bVar, long j3) {
        this.c = j;
        this.b = cncVar;
        this.m = x08Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = cybVar;
        this.n = q1bVar;
        this.l = m41Var;
        this.o = r1bVar;
        this.p = s1bVar;
        this.i = j3;
    }
}
