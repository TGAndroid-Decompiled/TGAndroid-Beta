package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class gz2 implements vie {
    public final byte a;
    public Object b;
    public volatile Object c;

    public gz2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (vie) this.c;
                if (obj == bm2.f) {
                    obj = ho4.x("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return ho4.x("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        vie vieVar = (vie) this.c;
        bm2 bm2Var = bm2.f;
        if (vieVar != bm2Var) {
            synchronized (this) {
                if (((vie) this.c) != bm2Var) {
                    Object zza = ((vie) this.c).zza();
                    this.b = zza;
                    this.c = bm2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public gz2(byte b) {
        this.a = b;
    }
}
