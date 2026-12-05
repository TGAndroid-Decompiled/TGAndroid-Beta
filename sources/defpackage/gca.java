package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class gca implements Runnable {
    public final byte a;
    public final kea b;
    public final TLObject c;
    public final e97 d;
    public final String e;
    public final wda f;
    public final boolean h;
    public final wda n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public gca(kea keaVar, TLObject tLObject, e97 e97Var, String str, wda wdaVar, boolean z, wda wdaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = tLObject;
        this.d = e97Var;
        this.e = str;
        this.f = wdaVar;
        this.h = z;
        this.n = wdaVar2;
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
