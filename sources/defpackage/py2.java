package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class py2 implements p5h {
    public final byte a;
    public Object b;
    public volatile Object c;

    public py2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (p5h) this.c;
                if (obj == lo7.e) {
                    obj = zt6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return zt6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        p5h p5hVar = (p5h) this.c;
        lo7 lo7Var = lo7.e;
        if (p5hVar != lo7Var) {
            synchronized (this) {
                if (((p5h) this.c) != lo7Var) {
                    Object zza = ((p5h) this.c).zza();
                    this.b = zza;
                    this.c = lo7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public py2(byte b) {
        this.a = b;
    }
}
