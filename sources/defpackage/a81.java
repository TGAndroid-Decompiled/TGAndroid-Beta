package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class a81 implements ofc {
    public final b81 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public a81(b81 b81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = b81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        b81 b81Var = this.a;
        b81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (b81Var.d == null) {
                b81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            b81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (b81Var instanceof yd7) {
                b81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            b81Var.a(pair, obj5);
            hm.c3(new lh((Object) b81Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            b81Var.g(this.d, this.e, obj2);
            b81Var.a(pair, obj2);
        }
        hm.c3(new lh((Object) b81Var, (Object) pair, obj2, true, (byte) 2));
    }
}
