package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ey7 implements jic {
    public final nxa a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final stb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final b41 k;
    public final oxa l;
    public final pxa m;

    public ey7(nxa nxaVar, long j, long j2, Context context, int i, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, b41 b41Var, oxa oxaVar, pxa pxaVar) {
        this.a = nxaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = stbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = b41Var;
        this.l = oxaVar;
        this.m = pxaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        nxa nxaVar = this.a;
        nxaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        stb stbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            s46 s46Var = new s46(context, i2, this.g, this.h, this.i, this.j, stbVar, nxaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = pf6.M0(2131749269, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(pf6.a0(null, null, 2131749270, pf6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            alertDialog$Builder.j(pf6.M0(2131746459, null), new ru0(longValue, nxaVar, i2, j, s46Var));
            alertDialog$Builder.o();
            return;
        }
        kx7.T0(context, i2, stbVar, j, 2131749567);
    }
}
