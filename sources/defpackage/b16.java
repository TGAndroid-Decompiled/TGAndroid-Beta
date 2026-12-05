package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class b16 implements q54 {
    public static final y06 e = new y06((byte) 0);
    public static final z06 f = new okc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((pkc) obj2).b((String) obj);
                    return;
                default:
                    ((pkc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final z06 g = new okc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((pkc) obj2).b((String) obj);
                    return;
                default:
                    ((pkc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final a16 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final y06 c;
    public boolean d;

    public b16() {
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
    public final q54 a(Class cls, gx7 gx7Var) {
        this.a.put(cls, gx7Var);
        this.b.remove(cls);
        return this;
    }
}
