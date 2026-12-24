package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class v36 implements l64 {
    public static final s36 e = new s36((byte) 0);
    public static final t36 f = new lqc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((mqc) obj2).b((String) obj);
                    return;
                default:
                    ((mqc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final t36 g = new lqc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((mqc) obj2).b((String) obj);
                    return;
                default:
                    ((mqc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final u36 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final s36 c;
    public boolean d;

    public v36() {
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
    public final l64 a(Class cls, m08 m08Var) {
        this.a.put(cls, m08Var);
        this.b.remove(cls);
        return this;
    }
}
