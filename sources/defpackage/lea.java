package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class lea implements Runnable {
    public final byte a;
    public final qga b;
    public final TLObject c;
    public final ab7 d;
    public final String e;
    public final cga f;
    public final boolean h;
    public final cga n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public lea(qga qgaVar, TLObject tLObject, ab7 ab7Var, String str, cga cgaVar, boolean z, cga cgaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = tLObject;
        this.d = ab7Var;
        this.e = str;
        this.f = cgaVar;
        this.h = z;
        this.n = cgaVar2;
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
