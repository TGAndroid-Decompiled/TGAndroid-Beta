package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class baa implements Runnable {
    public final byte a;
    public final hba b;
    public final TLMethod c;
    public final z77 d;
    public final String e;
    public final waa f;
    public final boolean h;
    public final waa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public baa(hba hbaVar, TLMethod tLMethod, z77 z77Var, String str, waa waaVar, boolean z, waa waaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = tLMethod;
        this.d = z77Var;
        this.e = str;
        this.f = waaVar;
        this.h = z;
        this.n = waaVar2;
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
