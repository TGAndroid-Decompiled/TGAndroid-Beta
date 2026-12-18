package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class o86 implements h94 {
    public static final l86 e = new l86((byte) 0);
    public static final m86 f = new hwc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((iwc) obj2).b((String) obj);
                    return;
                default:
                    ((iwc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final m86 h = new hwc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((iwc) obj2).b((String) obj);
                    return;
                default:
                    ((iwc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final n86 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final l86 c;
    public boolean d;

    public o86() {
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
    public final h94 a(Class cls, j58 j58Var) {
        this.a.put(cls, j58Var);
        this.b.remove(cls);
        return this;
    }
}
