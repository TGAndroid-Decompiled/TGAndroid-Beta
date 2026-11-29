package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class f8a implements Runnable {
    public final byte a;
    public final jaa b;
    public final TLObject c;
    public final s67 d;
    public final String e;
    public final v9a f;
    public final boolean h;
    public final v9a n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public f8a(jaa jaaVar, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.h = z;
        this.n = v9aVar2;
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
