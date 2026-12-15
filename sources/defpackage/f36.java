package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class f36 implements k64 {
    public static final c36 e = new c36((byte) 0);
    public static final d36 f = new zmc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((anc) obj2).b((String) obj);
                    return;
                default:
                    ((anc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final d36 h = new zmc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((anc) obj2).b((String) obj);
                    return;
                default:
                    ((anc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final e36 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final c36 c;
    public boolean d;

    public f36() {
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
    public final k64 a(Class cls, cz7 cz7Var) {
        this.a.put(cls, cz7Var);
        this.b.remove(cls);
        return this;
    }
}
