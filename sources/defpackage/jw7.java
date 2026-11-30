package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class jw7 implements ggc {
    public final pva a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final trb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final e31 k;
    public final qva l;
    public final rva m;

    public jw7(pva pvaVar, long j, long j2, Context context, int i, trb trbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, e31 e31Var, qva qvaVar, rva rvaVar) {
        this.a = pvaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = trbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = e31Var;
        this.l = qvaVar;
        this.m = rvaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        pva pvaVar = this.a;
        pvaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        trb trbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            a36 a36Var = new a36(context, i2, this.g, this.h, this.i, this.j, trbVar, pvaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
            String M0 = xd6.M0(2131749269, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = hl.T2(xd6.a0(null, null, 2131749270, xd6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.j(xd6.M0(2131746464, null), new tt0(longValue, pvaVar, i2, j, a36Var));
            alertDialog$Builder.o();
            return;
        }
        pv7.Z0(context, i2, trbVar, j, 2131749567);
    }
}
