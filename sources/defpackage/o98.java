package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class o98 implements dyc {
    public final byte a = 0;
    public final kyc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final h8c g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final d61 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public o98(kyc kycVar, long j, long j2, Context context, int i, h8c h8cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d61 d61Var, Runnable runnable, Runnable runnable2, h99 h99Var, cbb cbbVar) {
        this.b = kycVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = h8cVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = d61Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = h99Var;
        this.p = cbbVar;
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
                x88 x88Var = (x88) obj5;
                ibb ibbVar = (ibb) obj4;
                jbb jbbVar = (jbb) runnable;
                kbb kbbVar = (kbb) obj3;
                we5 we5Var = (we5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                kyc kycVar = this.b;
                if (we5Var != null && we5Var.b == j) {
                    kycVar.a(we5Var);
                    return;
                }
                kycVar.a(null);
                Context context = this.e;
                int i = this.f;
                h8c h8cVar = this.g;
                if (we5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    z98.y(context, i, h8cVar, x88Var.j(), tL_error, this.i);
                    return;
                }
                x88Var.dismiss();
                String M0 = xo6.M0(2131749284, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                z98.x(tL_starGiftUnique, M0, null);
                z98.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, h8cVar, ibbVar, this.l, jbbVar, kbbVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                h99 h99Var = (h99) runnable;
                cbb cbbVar = (cbb) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                kyc kycVar2 = this.b;
                kycVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                h8c h8cVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    m98 m98Var = new m98(context2, i3, this.h, this.i, this.j, this.k, h8cVar2, kycVar2, this.l, runnable2, runnable3, h99Var, cbbVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, context2);
                    String M02 = xo6.M0(2131749162, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M02;
                    efVar.X = cn.W2(xo6.a0(null, null, 2131749163, xo6.a0(null, null, 2131749480, c.u(longValue, false))));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(xo6.M0(2131746306, null), new pw0(longValue, kycVar2, i3, j2, m98Var));
                    alertDialog$Builder.o();
                    return;
                }
                x88.U0(context2, i3, h8cVar2, j2, 2131749472);
                return;
        }
    }

    public o98(long j, kyc kycVar, x88 x88Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h8c h8cVar, ibb ibbVar, d61 d61Var, jbb jbbVar, kbb kbbVar, long j3) {
        this.c = j;
        this.b = kycVar;
        this.m = x88Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = h8cVar;
        this.n = ibbVar;
        this.l = d61Var;
        this.o = jbbVar;
        this.p = kbbVar;
        this.i = j3;
    }
}
