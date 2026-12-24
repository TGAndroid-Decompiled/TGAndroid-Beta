package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class ea1 implements hyc {
    public final fa1 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public ea1(fa1 fa1Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = fa1Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        fa1 fa1Var = this.a;
        fa1Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (fa1Var.d == null) {
                fa1Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            fa1Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (fa1Var instanceof op7) {
                fa1Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            fa1Var.a(pair, obj5);
            cn.g3(new gi((Object) fa1Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            fa1Var.g(this.d, this.e, obj2);
            fa1Var.a(pair, obj2);
        }
        cn.g3(new gi((Object) fa1Var, (Object) pair, obj2, true, (byte) 2));
    }
}
