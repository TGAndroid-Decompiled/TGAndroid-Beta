package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class i81 implements vjf {
    public final j81 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public i81(j81 j81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = j81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        j81 j81Var = this.a;
        j81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (j81Var.d == null) {
                j81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            j81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (j81Var instanceof ff7) {
                j81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            j81Var.a(pair, obj5);
            pm.h3(new gi((Object) j81Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            j81Var.g(this.d, this.e, obj2);
            j81Var.a(pair, obj2);
        }
        pm.h3(new gi((Object) j81Var, (Object) pair, obj2, true, (byte) 2));
    }
}
