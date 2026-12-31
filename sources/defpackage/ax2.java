package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class ax2 implements ddh {
    public final byte a;
    public Object b;
    public volatile Object c;

    public ax2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (ddh) this.c;
                if (obj == fk7.f) {
                    obj = zo6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return zo6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        ddh ddhVar = (ddh) this.c;
        fk7 fk7Var = fk7.f;
        if (ddhVar != fk7Var) {
            synchronized (this) {
                if (((ddh) this.c) != fk7Var) {
                    Object zza = ((ddh) this.c).zza();
                    this.b = zza;
                    this.c = fk7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public ax2(byte b) {
        this.a = b;
    }
}
