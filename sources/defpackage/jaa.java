package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class jaa implements Runnable {
    public final byte a;
    public final oca b;
    public final TLObject c;
    public final z77 d;
    public final String e;
    public final aca f;
    public final boolean h;
    public final aca n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public jaa(oca ocaVar, TLObject tLObject, z77 z77Var, String str, aca acaVar, boolean z, aca acaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = tLObject;
        this.d = z77Var;
        this.e = str;
        this.f = acaVar;
        this.h = z;
        this.n = acaVar2;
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
