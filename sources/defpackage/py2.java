package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class py2 implements abe {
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
                Object obj = (abe) this.c;
                if (obj == gl2.f) {
                    obj = jg4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return jg4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        abe abeVar = (abe) this.c;
        gl2 gl2Var = gl2.f;
        if (abeVar != gl2Var) {
            synchronized (this) {
                if (((abe) this.c) != gl2Var) {
                    Object zza = ((abe) this.c).zza();
                    this.b = zza;
                    this.c = gl2Var;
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
