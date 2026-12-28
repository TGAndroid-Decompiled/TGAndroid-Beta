package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class ny2 implements v1h {
    public final byte a;
    public Object b;
    public volatile Object c;

    public ny2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (v1h) this.c;
                if (obj == gn7.e) {
                    obj = ss6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return ss6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        v1h v1hVar = (v1h) this.c;
        gn7 gn7Var = gn7.e;
        if (v1hVar != gn7Var) {
            synchronized (this) {
                if (((v1h) this.c) != gn7Var) {
                    Object zza = ((v1h) this.c).zza();
                    this.b = zza;
                    this.c = gn7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public ny2(byte b) {
        this.a = b;
    }
}
