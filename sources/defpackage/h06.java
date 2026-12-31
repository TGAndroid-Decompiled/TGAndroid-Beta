package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class h06 implements v44 {
    public static final e06 e = new e06((byte) 0);
    public static final f06 f = new hkf() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((ikf) obj2).b((String) obj);
                    return;
                default:
                    ((ikf) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final f06 h = new hkf() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((ikf) obj2).b((String) obj);
                    return;
                default:
                    ((ikf) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final g06 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final e06 c;
    public boolean d;

    public h06() {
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
    public final v44 a(Class cls, lw7 lw7Var) {
        this.a.put(cls, lw7Var);
        this.b.remove(cls);
        return this;
    }
}
