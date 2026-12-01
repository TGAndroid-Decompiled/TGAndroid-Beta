package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class nx7 implements lhc {
    public final twa a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final ysb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final p31 k;
    public final uwa l;
    public final vwa m;

    public nx7(twa twaVar, long j, long j2, Context context, int i, ysb ysbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, p31 p31Var, uwa uwaVar, vwa vwaVar) {
        this.a = twaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = ysbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = p31Var;
        this.l = uwaVar;
        this.m = vwaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        twa twaVar = this.a;
        twaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        ysb ysbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            y36 y36Var = new y36(context, i2, this.g, this.h, this.i, this.j, ysbVar, twaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
            String M0 = ve6.M0(2131749269, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ve6.a0(null, null, 2131749270, ve6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            alertDialog$Builder.j(ve6.M0(2131746464, null), new fu0(longValue, twaVar, i2, j, y36Var));
            alertDialog$Builder.o();
            return;
        }
        tw7.T0(context, i2, ysbVar, j, 2131749567);
    }
}
