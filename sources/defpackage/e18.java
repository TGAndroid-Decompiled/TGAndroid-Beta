package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class e18 implements qmc {
    public final byte a = 0;
    public final xmc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final yxb g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final m41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public e18(xmc xmcVar, long j, long j2, Context context, int i, yxb yxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.b = xmcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = yxbVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = m41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = i49Var;
        this.p = l1bVar;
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
                u08 u08Var = (u08) obj5;
                n1b n1bVar = (n1b) obj4;
                o1b o1bVar = (o1b) runnable;
                p1b p1bVar = (p1b) obj3;
                w85 w85Var = (w85) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                xmc xmcVar = this.b;
                if (w85Var != null && w85Var.b == j) {
                    xmcVar.a(w85Var);
                    return;
                }
                xmcVar.a(null);
                Context context = this.e;
                int i = this.f;
                yxb yxbVar = this.g;
                if (w85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    v18.y(context, i, yxbVar, u08Var.j(), tL_error, this.i);
                    return;
                }
                u08Var.dismiss();
                String M0 = hi6.M0(2131749354, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                v18.x(tL_starGiftUnique, M0, null);
                v18.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, yxbVar, n1bVar, this.l, o1bVar, p1bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                i49 i49Var = (i49) runnable;
                l1b l1bVar = (l1b) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                xmc xmcVar2 = this.b;
                xmcVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                yxb yxbVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    j18 j18Var = new j18(context2, i3, this.h, this.i, this.j, this.k, yxbVar2, xmcVar2, this.l, runnable2, runnable3, i49Var, l1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar2, context2);
                    String M02 = hi6.M0(2131749244, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(hi6.a0(null, null, 2131749245, hi6.a0(null, null, 2131749550, c.s(longValue, false))));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(hi6.M0(2131746387, null), new cv0(longValue, xmcVar2, i3, j2, j18Var));
                    alertDialog$Builder.o();
                    return;
                }
                u08.T0(context2, i3, yxbVar2, j2, 2131749542);
                return;
        }
    }

    public e18(long j, xmc xmcVar, u08 u08Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yxb yxbVar, n1b n1bVar, m41 m41Var, o1b o1bVar, p1b p1bVar, long j3) {
        this.c = j;
        this.b = xmcVar;
        this.m = u08Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = yxbVar;
        this.n = n1bVar;
        this.l = m41Var;
        this.o = o1bVar;
        this.p = p1bVar;
        this.i = j3;
    }
}
