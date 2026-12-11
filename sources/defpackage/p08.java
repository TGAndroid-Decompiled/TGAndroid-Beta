package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class p08 implements qkc {
    public final zza a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final ewb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final m41 k;
    public final a0b l;
    public final b0b m;

    public p08(zza zzaVar, long j, long j2, Context context, int i, ewb ewbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, a0b a0bVar, b0b b0bVar) {
        this.a = zzaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = ewbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = m41Var;
        this.l = a0bVar;
        this.m = b0bVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        zza zzaVar = this.a;
        zzaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        ewb ewbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            c66 c66Var = new c66(context, i2, this.g, this.h, this.i, this.j, ewbVar, zzaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            String M0 = jh6.M0(2131749253, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = am.V2(jh6.a0(null, null, 2131749254, jh6.a0(null, null, 2131749559, c.s(longValue, false))));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.j(jh6.M0(2131746403, null), new cv0(longValue, zzaVar, i2, j, c66Var));
            alertDialog$Builder.o();
            return;
        }
        sz7.T0(context, i2, ewbVar, j, 2131749551);
    }
}
