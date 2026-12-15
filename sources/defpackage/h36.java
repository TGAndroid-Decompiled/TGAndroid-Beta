package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class h36 implements m64 {
    public static final e36 e = new e36((byte) 0);
    public static final f36 f = new gnc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((hnc) obj2).b((String) obj);
                    return;
                default:
                    ((hnc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final f36 g = new gnc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((hnc) obj2).b((String) obj);
                    return;
                default:
                    ((hnc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final g36 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final e36 c;
    public boolean d;

    public h36() {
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
    public final m64 a(Class cls, fz7 fz7Var) {
        this.a.put(cls, fz7Var);
        this.b.remove(cls);
        return this;
    }
}
