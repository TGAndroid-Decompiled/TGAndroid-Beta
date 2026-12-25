package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class o13 implements yqe {
    public final byte a;
    public Object b;
    public volatile Object c;

    public o13() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (yqe) this.c;
                if (obj == zt7.e) {
                    obj = jz6.n("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return jz6.n("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        yqe yqeVar = (yqe) this.c;
        zt7 zt7Var = zt7.e;
        if (yqeVar != zt7Var) {
            synchronized (this) {
                if (((yqe) this.c) != zt7Var) {
                    Object zza = ((yqe) this.c).zza();
                    this.b = zza;
                    this.c = zt7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public o13(byte b) {
        this.a = b;
    }
}
