package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class e81 implements jkc {
    public final f81 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public e81(f81 f81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = f81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        f81 f81Var = this.a;
        f81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (f81Var.d == null) {
                f81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            f81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (f81Var instanceof qg7) {
                f81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            f81Var.a(pair, obj5);
            ul.e3(new zg((Object) f81Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            f81Var.g(this.d, this.e, obj2);
            f81Var.a(pair, obj2);
        }
        ul.e3(new zg((Object) f81Var, (Object) pair, obj2, true, (byte) 2));
    }
}
