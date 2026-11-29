package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class ry5 implements r44 {
    public static final oy5 e = new oy5((byte) 0);
    public static final py5 f = new agc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((bgc) obj2).b((String) obj);
                    return;
                default:
                    ((bgc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final py5 h = new agc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((bgc) obj2).b((String) obj);
                    return;
                default:
                    ((bgc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final qy5 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final oy5 c;
    public boolean d;

    public ry5() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, h);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, n);
        hashMap.remove(Date.class);
    }

    @Override
    public final r44 a(Class cls, et7 et7Var) {
        this.a.put(cls, et7Var);
        this.b.remove(cls);
        return this;
    }
}
