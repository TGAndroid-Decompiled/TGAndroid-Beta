package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class r06 implements p54 {
    public static final o06 e = new o06((byte) 0);
    public static final p06 f = new zic() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((ajc) obj2).b((String) obj);
                    return;
                default:
                    ((ajc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final p06 g = new zic() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((ajc) obj2).b((String) obj);
                    return;
                default:
                    ((ajc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final q06 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final o06 c;
    public boolean d;

    public r06() {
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
    public final p54 a(Class cls, xv7 xv7Var) {
        this.a.put(cls, xv7Var);
        this.b.remove(cls);
        return this;
    }
}
