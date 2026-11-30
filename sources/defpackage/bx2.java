package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class bx2 implements e7e {
    public final byte a;
    public Object b;
    public volatile Object c;

    public bx2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (e7e) this.c;
                if (obj == zj2.f) {
                    obj = me4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return me4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        e7e e7eVar = (e7e) this.c;
        zj2 zj2Var = zj2.f;
        if (e7eVar != zj2Var) {
            synchronized (this) {
                if (((e7e) this.c) != zj2Var) {
                    Object zza = ((e7e) this.c).zza();
                    this.b = zza;
                    this.c = zj2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public bx2(byte b) {
        this.a = b;
    }
}
