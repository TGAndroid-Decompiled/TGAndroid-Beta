package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class m71 implements phc {
    public final n71 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public m71(n71 n71Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = n71Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        n71 n71Var = this.a;
        n71Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (n71Var.d == null) {
                n71Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            n71Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (n71Var instanceof ff7) {
                n71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            n71Var.a(pair, obj5);
            gl.d3(new kg((Object) n71Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            n71Var.g(this.d, this.e, obj2);
            n71Var.a(pair, obj2);
        }
        gl.d3(new kg((Object) n71Var, (Object) pair, obj2, true, (byte) 2));
    }
}
