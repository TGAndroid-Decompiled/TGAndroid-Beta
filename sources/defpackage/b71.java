package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class b71 implements kgc {
    public final c71 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public b71(c71 c71Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = c71Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        c71 c71Var = this.a;
        c71Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (c71Var.d == null) {
                c71Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            c71Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (c71Var instanceof ee7) {
                c71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            c71Var.a(pair, obj5);
            hl.d3(new lg((Object) c71Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            c71Var.g(this.d, this.e, obj2);
            c71Var.a(pair, obj2);
        }
        hl.d3(new lg((Object) c71Var, (Object) pair, obj2, true, (byte) 2));
    }
}
