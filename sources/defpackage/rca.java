package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class rca implements Runnable {
    public final byte a;
    public final vea b;
    public final TLObject c;
    public final k97 d;
    public final String e;
    public final hea f;
    public final boolean h;
    public final hea n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public rca(vea veaVar, TLObject tLObject, k97 k97Var, String str, hea heaVar, boolean z, hea heaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = tLObject;
        this.d = k97Var;
        this.e = str;
        this.f = heaVar;
        this.h = z;
        this.n = heaVar2;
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
