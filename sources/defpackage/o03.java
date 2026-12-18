package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class o03 implements spe {
    public final byte a;
    public Object b;
    public volatile Object c;

    public o03() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (spe) this.c;
                if (obj == bt7.e) {
                    obj = ny6.m("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return ny6.m("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        spe speVar = (spe) this.c;
        bt7 bt7Var = bt7.e;
        if (speVar != bt7Var) {
            synchronized (this) {
                if (((spe) this.c) != bt7Var) {
                    Object zza = ((spe) this.c).zza();
                    this.b = zza;
                    this.c = bt7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public o03(byte b) {
        this.a = b;
    }
}
