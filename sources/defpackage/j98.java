package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class j98 implements jhe {
    public final byte a = 0;
    public final qhe b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final krd g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final x51 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public j98(qhe qheVar, long j, long j2, Context context, int i, krd krdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, x51 x51Var, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.b = qheVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = krdVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = x51Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = d99Var;
        this.p = uabVar;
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
                s88 s88Var = (s88) obj5;
                zab zabVar = (zab) obj4;
                abb abbVar = (abb) runnable;
                bbb bbbVar = (bbb) obj3;
                pe5 pe5Var = (pe5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qhe qheVar = this.b;
                if (pe5Var != null && pe5Var.b == j) {
                    qheVar.a(pe5Var);
                    return;
                }
                qheVar.a(null);
                Context context = this.e;
                int i = this.f;
                krd krdVar = this.g;
                if (pe5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    u98.y(context, i, krdVar, s88Var.j(), tL_error, this.i);
                    return;
                }
                s88Var.dismiss();
                String M0 = qo6.M0(2131749287, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                u98.x(tL_starGiftUnique, M0, null);
                u98.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, krdVar, zabVar, this.l, abbVar, bbbVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                d99 d99Var = (d99) runnable;
                uab uabVar = (uab) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                qhe qheVar2 = this.b;
                qheVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                krd krdVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    h98 h98Var = new h98(context2, i3, this.h, this.i, this.j, this.k, krdVar2, qheVar2, this.l, runnable2, runnable3, d99Var, uabVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, context2);
                    String M02 = qo6.M0(2131749165, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M02;
                    dfVar.X = an.X2(qo6.a0(null, null, 2131749166, qo6.a0(null, null, 2131749483, c.u(longValue, false))));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(qo6.M0(2131746309, null), new kw0(longValue, qheVar2, i3, j2, h98Var));
                    alertDialog$Builder.o();
                    return;
                }
                s88.U0(context2, i3, krdVar2, j2, 2131749475);
                return;
        }
    }

    public j98(long j, qhe qheVar, s88 s88Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, krd krdVar, zab zabVar, x51 x51Var, abb abbVar, bbb bbbVar, long j3) {
        this.c = j;
        this.b = qheVar;
        this.m = s88Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = krdVar;
        this.n = zabVar;
        this.l = x51Var;
        this.o = abbVar;
        this.p = bbbVar;
        this.i = j3;
    }
}
