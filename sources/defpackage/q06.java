package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class q06 implements p54 {
    public static final n06 e = new n06((byte) 0);
    public static final o06 f = new yic() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((zic) obj2).b((String) obj);
                    return;
                default:
                    ((zic) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final o06 g = new yic() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((zic) obj2).b((String) obj);
                    return;
                default:
                    ((zic) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final p06 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final n06 c;
    public boolean d;

    public q06() {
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
    public final p54 a(Class cls, wv7 wv7Var) {
        this.a.put(cls, wv7Var);
        this.b.remove(cls);
        return this;
    }
}
