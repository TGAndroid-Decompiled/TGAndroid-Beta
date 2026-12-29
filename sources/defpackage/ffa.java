package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class ffa implements Runnable {
    public final byte a;
    public final oha b;
    public final TLMethod c;
    public final dc7 d;
    public final String e;
    public final aha f;
    public final boolean h;
    public final aha n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public ffa(oha ohaVar, TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, boolean z, aha ahaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = tLMethod;
        this.d = dc7Var;
        this.e = str;
        this.f = ahaVar;
        this.h = z;
        this.n = ahaVar2;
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
