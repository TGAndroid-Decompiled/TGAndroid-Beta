package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class vna implements Runnable {
    public final byte a;
    public final eqa b;
    public final TLMethod c;
    public final fi7 d;
    public final String e;
    public final qpa f;
    public final boolean h;
    public final qpa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public vna(eqa eqaVar, TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, boolean z, qpa qpaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tLMethod;
        this.d = fi7Var;
        this.e = str;
        this.f = qpaVar;
        this.h = z;
        this.n = qpaVar2;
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
