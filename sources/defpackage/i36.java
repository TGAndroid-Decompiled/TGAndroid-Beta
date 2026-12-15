package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class i36 implements n64 {
    public static final f36 e = new f36((byte) 0);
    public static final g36 f = new inc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((jnc) obj2).b((String) obj);
                    return;
                default:
                    ((jnc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final g36 g = new inc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((jnc) obj2).b((String) obj);
                    return;
                default:
                    ((jnc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final h36 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final f36 c;
    public boolean d;

    public i36() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, h);
        hashMap.remove(Date.class);
    }

    @Override
    public final n64 a(Class cls, gz7 gz7Var) {
        this.a.put(cls, gz7Var);
        this.b.remove(cls);
        return this;
    }
}
