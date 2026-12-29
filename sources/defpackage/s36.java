package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class s36 implements t64 {
    public static final p36 e = new p36((byte) 0);
    public static final q36 f = new dcf() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((ecf) obj2).b((String) obj);
                    return;
                default:
                    ((ecf) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final q36 g = new dcf() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((ecf) obj2).b((String) obj);
                    return;
                default:
                    ((ecf) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final r36 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final p36 c;
    public boolean d;

    public s36() {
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
    public final t64 a(Class cls, s08 s08Var) {
        this.a.put(cls, s08Var);
        this.b.remove(cls);
        return this;
    }
}
