package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class kx7 implements ihc {
    public final qwa a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final vsb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final p31 k;
    public final rwa l;
    public final swa m;

    public kx7(qwa qwaVar, long j, long j2, Context context, int i, vsb vsbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, p31 p31Var, rwa rwaVar, swa swaVar) {
        this.a = qwaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = vsbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = p31Var;
        this.l = rwaVar;
        this.m = swaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        qwa qwaVar = this.a;
        qwaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        vsb vsbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            x36 x36Var = new x36(context, i2, this.g, this.h, this.i, this.j, vsbVar, qwaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
            String M0 = ue6.M0(2131749269, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ue6.a0(null, null, 2131749270, ue6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.j(ue6.M0(2131746464, null), new fu0(longValue, qwaVar, i2, j, x36Var));
            alertDialog$Builder.o();
            return;
        }
        qw7.T0(context, i2, vsbVar, j, 2131749567);
    }
}
