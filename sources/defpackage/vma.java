package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class vma implements Runnable {
    public final byte a;
    public final epa b;
    public final TLMethod c;
    public final qh7 d;
    public final String e;
    public final qoa f;
    public final boolean h;
    public final qoa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public vma(epa epaVar, TLMethod tLMethod, qh7 qh7Var, String str, qoa qoaVar, boolean z, qoa qoaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = tLMethod;
        this.d = qh7Var;
        this.e = str;
        this.f = qoaVar;
        this.h = z;
        this.n = qoaVar2;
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
