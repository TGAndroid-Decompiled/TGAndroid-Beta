package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class lda implements Runnable {
    public final byte a;
    public final qfa b;
    public final TLObject c;
    public final pa7 d;
    public final String e;
    public final cfa f;
    public final boolean h;
    public final cfa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public lda(qfa qfaVar, TLObject tLObject, pa7 pa7Var, String str, cfa cfaVar, boolean z, cfa cfaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = tLObject;
        this.d = pa7Var;
        this.e = str;
        this.f = cfaVar;
        this.h = z;
        this.n = cfaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
            case 1:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
            default:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
        }
    }
}
