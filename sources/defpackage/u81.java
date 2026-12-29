package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class u81 implements rbf {
    public final v81 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public u81(v81 v81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = v81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        v81 v81Var = this.a;
        v81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (v81Var.d == null) {
                v81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            v81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (v81Var instanceof lj7) {
                v81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            v81Var.a(pair, obj5);
            nm.h3(new di((Object) v81Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            v81Var.g(this.d, this.e, obj2);
            v81Var.a(pair, obj2);
        }
        nm.h3(new di((Object) v81Var, (Object) pair, obj2, true, (byte) 2));
    }
}
