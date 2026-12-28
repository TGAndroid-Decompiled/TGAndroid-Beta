package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class m18 implements w7f {
    public final byte a = 0;
    public final d8f b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final wie g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final u41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public m18(d8f d8fVar, long j, long j2, Context context, int i, wie wieVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, u41 u41Var, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.b = d8fVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = wieVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = u41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = qy8Var;
        this.p = szaVar;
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
                c18 c18Var = (c18) obj5;
                yza yzaVar = (yza) obj4;
                zza zzaVar = (zza) runnable;
                a0b a0bVar = (a0b) obj3;
                ma5 ma5Var = (ma5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                d8f d8fVar = this.b;
                if (ma5Var != null && ma5Var.b == j) {
                    d8fVar.a(ma5Var);
                    return;
                }
                d8fVar.a(null);
                Context context = this.e;
                int i = this.f;
                wie wieVar = this.g;
                if (ma5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    d28.y(context, i, wieVar, c18Var.i(), tL_error, this.i);
                    return;
                }
                c18Var.dismiss();
                String M0 = ki6.M0(2131749287, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                d28.x(tL_starGiftUnique, M0, null);
                d28.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, wieVar, yzaVar, this.l, zzaVar, a0bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                qy8 qy8Var = (qy8) runnable;
                sza szaVar = (sza) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                d8f d8fVar2 = this.b;
                d8fVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                wie wieVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    r18 r18Var = new r18(context2, i3, this.h, this.i, this.j, this.k, wieVar2, d8fVar2, this.l, runnable2, runnable3, qy8Var, szaVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, context2);
                    String M02 = ki6.M0(2131749165, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M02;
                    zeVar.X = nm.X2(ki6.a0(null, null, 2131749166, ki6.a0(null, null, 2131749483, c.u(longValue, false))));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131746309, null), new kv0(longValue, d8fVar2, i3, j2, r18Var));
                    alertDialog$Builder.o();
                    return;
                }
                c18.U0(context2, i3, wieVar2, j2, 2131749475);
                return;
        }
    }

    public m18(long j, d8f d8fVar, c18 c18Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wie wieVar, yza yzaVar, u41 u41Var, zza zzaVar, a0b a0bVar, long j3) {
        this.c = j;
        this.b = d8fVar;
        this.m = c18Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = wieVar;
        this.n = yzaVar;
        this.l = u41Var;
        this.o = zzaVar;
        this.p = a0bVar;
        this.i = j3;
    }
}
