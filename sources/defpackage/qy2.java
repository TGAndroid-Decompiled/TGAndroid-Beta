package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class qy2 implements zae {
    public final byte a;
    public Object b;
    public volatile Object c;

    public qy2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (zae) this.c;
                if (obj == hl2.f) {
                    obj = en4.x("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return en4.x("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        zae zaeVar = (zae) this.c;
        hl2 hl2Var = hl2.f;
        if (zaeVar != hl2Var) {
            synchronized (this) {
                if (((zae) this.c) != hl2Var) {
                    Object zza = ((zae) this.c).zza();
                    this.b = zza;
                    this.c = hl2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public qy2(byte b) {
        this.a = b;
    }
}
