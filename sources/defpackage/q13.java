package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class q13 implements hse {
    public final byte a;
    public Object b;
    public volatile Object c;

    public q13() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (hse) this.c;
                if (obj == nu7.e) {
                    obj = yz6.m("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return yz6.m("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        hse hseVar = (hse) this.c;
        nu7 nu7Var = nu7.e;
        if (hseVar != nu7Var) {
            synchronized (this) {
                if (((hse) this.c) != nu7Var) {
                    Object zza = ((hse) this.c).zza();
                    this.b = zza;
                    this.c = nu7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public q13(byte b) {
        this.a = b;
    }
}
