package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class az7 implements Runnable {
    public final Context a;
    public final int b;
    public final nxc c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final wue h;
    public final yjf n;
    public final j41 r;
    public final Runnable s;
    public final Runnable w;
    public final nv8 x;
    public final yua y;

    public az7(Context context, int i, nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wue wueVar, yjf yjfVar, j41 j41Var, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.a = context;
        this.b = i;
        this.c = nxcVar;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = wueVar;
        this.n = yjfVar;
        this.r = j41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = nv8Var;
        this.y = yuaVar;
    }

    @Override
    public final void run() {
        mz7.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
