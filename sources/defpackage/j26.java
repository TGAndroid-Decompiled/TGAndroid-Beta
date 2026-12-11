package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class j26 implements w54 {
    public static final g26 e = new g26((byte) 0);
    public static final h26 f = new glc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((hlc) obj2).b((String) obj);
                    return;
                default:
                    ((hlc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final h26 g = new glc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((hlc) obj2).b((String) obj);
                    return;
                default:
                    ((hlc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final i26 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final g26 c;
    public boolean d;

    public j26() {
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
    public final w54 a(Class cls, fy7 fy7Var) {
        this.a.put(cls, fy7Var);
        this.b.remove(cls);
        return this;
    }
}
