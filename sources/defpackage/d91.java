package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class d91 implements vvc {
    public final e91 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public d91(e91 e91Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = e91Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        e91 e91Var = this.a;
        e91Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (e91Var.d == null) {
                e91Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            e91Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (e91Var instanceof co7) {
                e91Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            e91Var.a(pair, obj5);
            cm.f3(new gh((Object) e91Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            e91Var.g(this.d, this.e, obj2);
            e91Var.a(pair, obj2);
        }
        cm.f3(new gh((Object) e91Var, (Object) pair, obj2, true, (byte) 2));
    }
}
