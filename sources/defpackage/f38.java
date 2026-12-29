package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class f38 implements Runnable {
    public final m1b H;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final ule e;
    public final ubf f;
    public final v41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final um9 y;

    public f38(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ule uleVar, ubf ubfVar, v41 v41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = uleVar;
        this.f = ubfVar;
        this.h = v41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = um9Var;
        this.H = m1bVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        ule uleVar = this.e;
        ubf ubfVar = this.f;
        v41 v41Var = this.h;
        n38 n38Var = new n38(context, i, j, tL_textWithEntities, z, uleVar, ubfVar, v41Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        ubfVar.a(Boolean.TRUE);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new e95(ubfVar, i, context, uleVar, v41Var, valueOf, this.d, n38Var));
    }
}
