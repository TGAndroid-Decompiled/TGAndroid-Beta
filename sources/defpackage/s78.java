package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class s78 implements rvc {
    public final byte a = 0;
    public final yvc b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final f6c g;
    public final TL_stars.TL_starGiftUnique h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final d51 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public s78(yvc yvcVar, long j, long j2, Context context, int i, f6c f6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d51 d51Var, Runnable runnable, Runnable runnable2, bb9 bb9Var, h9b h9bVar) {
        this.b = yvcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = f6cVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = d51Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = bb9Var;
        this.p = h9bVar;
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
                i78 i78Var = (i78) obj5;
                i9b i9bVar = (i9b) obj4;
                j9b j9bVar = (j9b) runnable;
                k9b k9bVar = (k9b) obj3;
                nd5 nd5Var = (nd5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yvc yvcVar = this.b;
                if (nd5Var != null && nd5Var.b == j) {
                    yvcVar.a(nd5Var);
                    return;
                }
                yvcVar.a(null);
                Context context = this.e;
                int i = this.f;
                f6c f6cVar = this.g;
                if (nd5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    j88.y(context, i, f6cVar, i78Var.j(), tL_error, this.i);
                    return;
                }
                i78Var.dismiss();
                String M0 = on6.M0(2131749330, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                j88.x(tL_starGiftUnique, M0, null);
                j88.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, f6cVar, i9bVar, this.l, j9bVar, k9bVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                bb9 bb9Var = (bb9) runnable;
                h9b h9bVar = (h9b) obj3;
                Long l = (Long) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                Boolean bool = Boolean.FALSE;
                yvc yvcVar2 = this.b;
                yvcVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                f6c f6cVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    x78 x78Var = new x78(context2, i3, this.h, this.i, this.j, this.k, f6cVar2, yvcVar2, this.l, runnable2, runnable3, bb9Var, h9bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context2);
                    String M02 = on6.M0(2131749208, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M02;
                    eeVar.X = cm.V2(on6.a0(null, null, 2131749209, on6.a0(null, null, 2131749526, c.s(longValue, false))));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131746351, null), new qv0(longValue, yvcVar2, i3, j2, x78Var));
                    alertDialog$Builder.o();
                    return;
                }
                i78.T0(context2, i3, f6cVar2, j2, 2131749518);
                return;
        }
    }

    public s78(long j, yvc yvcVar, i78 i78Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f6c f6cVar, i9b i9bVar, d51 d51Var, j9b j9bVar, k9b k9bVar, long j3) {
        this.c = j;
        this.b = yvcVar;
        this.m = i78Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = f6cVar;
        this.n = i9bVar;
        this.l = d51Var;
        this.o = j9bVar;
        this.p = k9bVar;
        this.i = j3;
    }
}
