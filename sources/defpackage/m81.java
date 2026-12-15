package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class m81 implements umc {
    public final n81 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public m81(n81 n81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = n81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        n81 n81Var = this.a;
        n81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (n81Var.d == null) {
                n81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            n81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (n81Var instanceof ii7) {
                n81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            n81Var.a(pair, obj5);
            bm.f3(new fh((Object) n81Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            n81Var.g(this.d, this.e, obj2);
            n81Var.a(pair, obj2);
        }
        bm.f3(new fh((Object) n81Var, (Object) pair, obj2, true, (byte) 2));
    }
}
