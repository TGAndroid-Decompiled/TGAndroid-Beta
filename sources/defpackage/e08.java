package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e08 implements xkc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final ewb f;
    public final zza g;
    public final m41 h;
    public final a0b i;
    public final b0b j;

    public e08(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ewb ewbVar, zza zzaVar, m41 m41Var, a0b a0bVar, b0b b0bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = ewbVar;
        this.g = zzaVar;
        this.h = m41Var;
        this.i = a0bVar;
        this.j = b0bVar;
    }

    @Override
    public final void a(Object obj) {
        b0b b0bVar = this.j;
        q08.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, b0bVar);
    }
}
