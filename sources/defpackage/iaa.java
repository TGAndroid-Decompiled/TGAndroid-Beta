package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class iaa implements Runnable {
    public final byte a;
    public final nca b;
    public final TLObject c;
    public final a87 d;
    public final String e;
    public final yba f;
    public final boolean h;
    public final yba n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public iaa(nca ncaVar, TLObject tLObject, a87 a87Var, String str, yba ybaVar, boolean z, yba ybaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = tLObject;
        this.d = a87Var;
        this.e = str;
        this.f = ybaVar;
        this.h = z;
        this.n = ybaVar2;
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
