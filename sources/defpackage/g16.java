package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class g16 implements u54 {
    public static final d16 e = new d16((byte) 0);
    public static final e16 f = new vkc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((wkc) obj2).b((String) obj);
                    return;
                default:
                    ((wkc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final e16 g = new vkc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((wkc) obj2).b((String) obj);
                    return;
                default:
                    ((wkc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final f16 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final d16 c;
    public boolean d;

    public g16() {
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
    public final u54 a(Class cls, nx7 nx7Var) {
        this.a.put(cls, nx7Var);
        this.b.remove(cls);
        return this;
    }
}
