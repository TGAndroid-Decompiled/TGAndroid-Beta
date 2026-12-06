package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class uz7 implements fkc {
    public final kza a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final nvb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final h41 k;
    public final lza l;
    public final mza m;

    public uz7(kza kzaVar, long j, long j2, Context context, int i, nvb nvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h41 h41Var, lza lzaVar, mza mzaVar) {
        this.a = kzaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = nvbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = h41Var;
        this.l = lzaVar;
        this.m = mzaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        kza kzaVar = this.a;
        kzaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        nvb nvbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            h56 h56Var = new h56(context, i2, this.g, this.h, this.i, this.j, nvbVar, kzaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
            String M0 = fg6.M0(2131749270, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = ul.U2(fg6.a0(null, null, 2131749271, fg6.a0(null, null, 2131749573, c.s(longValue, false))));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.j(fg6.M0(2131746420, null), new xu0(longValue, kzaVar, i2, j, h56Var));
            alertDialog$Builder.o();
            return;
        }
        az7.T0(context, i2, nvbVar, j, 2131749568);
    }
}
