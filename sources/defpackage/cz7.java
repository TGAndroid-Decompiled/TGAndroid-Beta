package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class cz7 implements yjf {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final wue f;
    public final yjf g;
    public final j41 h;
    public final Runnable i;
    public final Runnable j;
    public final nv8 k;
    public final yua l;

    public cz7(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wue wueVar, yjf yjfVar, j41 j41Var, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = wueVar;
        this.g = yjfVar;
        this.h = j41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = nv8Var;
        this.l = yuaVar;
    }

    @Override
    public final void a(Object obj) {
        yua yuaVar = this.l;
        mz7.d(this.a, this.b, (nxc) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, yuaVar);
    }
}
