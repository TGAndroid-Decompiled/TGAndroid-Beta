package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class dy7 implements iic {
    public final mxa a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final rtb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final b41 k;
    public final nxa l;
    public final oxa m;

    public dy7(mxa mxaVar, long j, long j2, Context context, int i, rtb rtbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, b41 b41Var, nxa nxaVar, oxa oxaVar) {
        this.a = mxaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = rtbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = b41Var;
        this.l = nxaVar;
        this.m = oxaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        mxa mxaVar = this.a;
        mxaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        rtb rtbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            r46 r46Var = new r46(context, i2, this.g, this.h, this.i, this.j, rtbVar, mxaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
            String M0 = of6.M0(2131749269, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(of6.a0(null, null, 2131749270, of6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.j(of6.M0(2131746459, null), new ru0(longValue, mxaVar, i2, j, r46Var));
            alertDialog$Builder.o();
            return;
        }
        jx7.T0(context, i2, rtbVar, j, 2131749567);
    }
}
