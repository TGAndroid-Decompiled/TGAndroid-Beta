package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class mea implements Runnable {
    public final byte a;
    public final rga b;
    public final TLObject c;
    public final bb7 d;
    public final String e;
    public final dga f;
    public final boolean h;
    public final dga n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public mea(rga rgaVar, TLObject tLObject, bb7 bb7Var, String str, dga dgaVar, boolean z, dga dgaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = tLObject;
        this.d = bb7Var;
        this.e = str;
        this.f = dgaVar;
        this.h = z;
        this.n = dgaVar2;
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
