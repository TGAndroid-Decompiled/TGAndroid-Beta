package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ox7 implements ohc {
    public final uwa a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final atb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final p31 k;
    public final vwa l;
    public final wwa m;

    public ox7(uwa uwaVar, long j, long j2, Context context, int i, atb atbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, p31 p31Var, vwa vwaVar, wwa wwaVar) {
        this.a = uwaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = atbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = p31Var;
        this.l = vwaVar;
        this.m = wwaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        uwa uwaVar = this.a;
        uwaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        atb atbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            x36 x36Var = new x36(context, i2, this.g, this.h, this.i, this.j, atbVar, uwaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
            String M0 = ue6.M0(2131749269, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ue6.a0(null, null, 2131749270, ue6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.j(ue6.M0(2131746459, null), new fu0(longValue, uwaVar, i2, j, x36Var));
            alertDialog$Builder.o();
            return;
        }
        uw7.T0(context, i2, atbVar, j, 2131749567);
    }
}
