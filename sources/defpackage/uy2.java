package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class uy2 implements uce {
    public final byte a;
    public Object b;
    public volatile Object c;

    public uy2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (uce) this.c;
                if (obj == ll2.f) {
                    obj = xg4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return xg4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        uce uceVar = (uce) this.c;
        ll2 ll2Var = ll2.f;
        if (uceVar != ll2Var) {
            synchronized (this) {
                if (((uce) this.c) != ll2Var) {
                    Object zza = ((uce) this.c).zza();
                    this.b = zza;
                    this.c = ll2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public uy2(byte b) {
        this.a = b;
    }
}
