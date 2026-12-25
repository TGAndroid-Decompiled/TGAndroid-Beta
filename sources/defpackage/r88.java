package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class r88 implements vwc {
    public final byte a = 0;
    public final cxc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final z6c g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final b61 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public r88(cxc cxcVar, long j, long j2, Context context, int i, z6c z6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, b61 b61Var, Runnable runnable, Runnable runnable2, s69 s69Var, cab cabVar) {
        this.b = cxcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = z6cVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = b61Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = s69Var;
        this.p = cabVar;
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
                a88 a88Var = (a88) obj5;
                jab jabVar = (jab) obj4;
                kab kabVar = (kab) runnable;
                lab labVar = (lab) obj3;
                se5 se5Var = (se5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cxc cxcVar = this.b;
                if (se5Var != null && se5Var.b == j) {
                    cxcVar.a(se5Var);
                    return;
                }
                cxcVar.a(null);
                Context context = this.e;
                int i = this.f;
                z6c z6cVar = this.g;
                if (se5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    b98.y(context, i, z6cVar, a88Var.j(), tL_error, this.i);
                    return;
                }
                a88Var.dismiss();
                String M0 = uo6.M0(2131749287, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                b98.x(tL_starGiftUnique, M0, null);
                b98.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, z6cVar, jabVar, this.l, kabVar, labVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                s69 s69Var = (s69) runnable;
                cab cabVar = (cab) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                cxc cxcVar2 = this.b;
                cxcVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                z6c z6cVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    p88 p88Var = new p88(context2, i3, this.h, this.i, this.j, this.k, z6cVar2, cxcVar2, this.l, runnable2, runnable3, s69Var, cabVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, context2);
                    String M02 = uo6.M0(2131749165, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M02;
                    efVar.X = cn.W2(uo6.a0(null, null, 2131749166, uo6.a0(null, null, 2131749483, c.u(longValue, false))));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(uo6.M0(2131746309, null), new ow0(longValue, cxcVar2, i3, j2, p88Var));
                    alertDialog$Builder.o();
                    return;
                }
                a88.U0(context2, i3, z6cVar2, j2, 2131749475);
                return;
        }
    }

    public r88(long j, cxc cxcVar, a88 a88Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, z6c z6cVar, jab jabVar, b61 b61Var, kab kabVar, lab labVar, long j3) {
        this.c = j;
        this.b = cxcVar;
        this.m = a88Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = z6cVar;
        this.n = jabVar;
        this.l = b61Var;
        this.o = kabVar;
        this.p = labVar;
        this.i = j3;
    }
}
