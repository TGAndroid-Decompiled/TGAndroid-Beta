package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class lv7 implements kfc {
    public final qua a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final wqb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final d41 k;
    public final rua l;
    public final sua m;

    public lv7(qua quaVar, long j, long j2, Context context, int i, wqb wqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d41 d41Var, rua ruaVar, sua suaVar) {
        this.a = quaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = wqbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = d41Var;
        this.l = ruaVar;
        this.m = suaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        qua quaVar = this.a;
        quaVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        wqb wqbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            s26 s26Var = new s26(context, i2, this.g, this.h, this.i, this.j, wqbVar, quaVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
            String M0 = nd6.M0(2131749245, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = hm.S2(nd6.a0(null, null, 2131749246, nd6.a0(null, null, 2131749548, c.s(longValue, false))));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.j(nd6.M0(2131746440, null), new tu0(longValue, quaVar, i2, j, s26Var));
            alertDialog$Builder.o();
            return;
        }
        ru7.Z0(context, i2, wqbVar, j, 2131749543);
    }
}
