package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class e38 implements nbf {
    public final byte a = 0;
    public final ubf b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final ule g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final v41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public e38(ubf ubfVar, long j, long j2, Context context, int i, ule uleVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, v41 v41Var, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.b = ubfVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = uleVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = v41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = um9Var;
        this.p = m1bVar;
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
                u28 u28Var = (u28) obj5;
                u1b u1bVar = (u1b) obj4;
                v1b v1bVar = (v1b) runnable;
                w1b w1bVar = (w1b) obj3;
                na5 na5Var = (na5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ubf ubfVar = this.b;
                if (na5Var != null && na5Var.b == j) {
                    ubfVar.a(na5Var);
                    return;
                }
                ubfVar.a(null);
                Context context = this.e;
                int i = this.f;
                ule uleVar = this.g;
                if (na5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    v38.y(context, i, uleVar, u28Var.i(), tL_error, this.i);
                    return;
                }
                u28Var.dismiss();
                String M0 = fj6.M0(2131749287, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                v38.x(tL_starGiftUnique, M0, null);
                v38.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, uleVar, u1bVar, this.l, v1bVar, w1bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                um9 um9Var = (um9) runnable;
                m1b m1bVar = (m1b) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                ubf ubfVar2 = this.b;
                ubfVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                ule uleVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    j38 j38Var = new j38(context2, i3, this.h, this.i, this.j, this.k, uleVar2, ubfVar2, this.l, runnable2, runnable3, um9Var, m1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, context2);
                    String M02 = fj6.M0(2131749165, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M02;
                    zeVar.X = nm.X2(fj6.a0(null, null, 2131749166, fj6.a0(null, null, 2131749483, c.u(longValue, false))));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131746276, null), new kv0(longValue, ubfVar2, i3, j2, j38Var));
                    alertDialog$Builder.o();
                    return;
                }
                u28.U0(context2, i3, uleVar2, j2, 2131749475);
                return;
        }
    }

    public e38(long j, ubf ubfVar, u28 u28Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ule uleVar, u1b u1bVar, v41 v41Var, v1b v1bVar, w1b w1bVar, long j3) {
        this.c = j;
        this.b = ubfVar;
        this.m = u28Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = uleVar;
        this.n = u1bVar;
        this.l = v41Var;
        this.o = v1bVar;
        this.p = w1bVar;
        this.i = j3;
    }
}
