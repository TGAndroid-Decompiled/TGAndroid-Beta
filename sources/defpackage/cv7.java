package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class cv7 implements zec {
    public final hua a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final kqb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final e31 k;
    public final iua l;
    public final jua m;

    public cv7(hua huaVar, long j, long j2, Context context, int i, kqb kqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, e31 e31Var, iua iuaVar, jua juaVar) {
        this.a = huaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = kqbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = e31Var;
        this.l = iuaVar;
        this.m = juaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        hua huaVar = this.a;
        huaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        kqb kqbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            x16 x16Var = new x16(context, i2, this.g, this.h, this.i, this.j, kqbVar, huaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
            String M0 = sc6.M0(2131749269, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(sc6.a0(null, null, 2131749270, sc6.a0(null, null, 2131749572, c.s(longValue, false))));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.j(sc6.M0(2131746464, null), new tt0(longValue, huaVar, i2, j, x16Var));
            alertDialog$Builder.o();
            return;
        }
        hu7.Z0(context, i2, kqbVar, j, 2131749567);
    }
}
