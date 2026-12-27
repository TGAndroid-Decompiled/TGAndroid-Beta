package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class su0 implements qhe {
    public final df a;
    public final Context b;
    public final int c;
    public final long d;
    public final pmc e;
    public final krd f;
    public final sw0 g;
    public final o h;

    public su0(df dfVar, Context context, int i, long j, pmc pmcVar, krd krdVar, sw0 sw0Var, o oVar) {
        this.a = dfVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = pmcVar;
        this.f = krdVar;
        this.g = sw0Var;
        this.h = oVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new dv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
