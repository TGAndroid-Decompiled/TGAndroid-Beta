package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class j81 implements ukc {
    public final k81 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public j81(k81 k81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = k81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        k81 k81Var = this.a;
        k81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (k81Var.d == null) {
                k81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            k81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (k81Var instanceof ih7) {
                k81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            k81Var.a(pair, obj5);
            am.f3(new eh((Object) k81Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            k81Var.g(this.d, this.e, obj2);
            k81Var.a(pair, obj2);
        }
        am.f3(new eh((Object) k81Var, (Object) pair, obj2, true, (byte) 2));
    }
}
