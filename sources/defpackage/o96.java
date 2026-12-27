package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class o96 implements ia4 {
    public static final l96 e = new l96((byte) 0);
    public static final m96 f = new zhe() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((aie) obj2).b((String) obj);
                    return;
                default:
                    ((aie) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final m96 h = new zhe() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((aie) obj2).b((String) obj);
                    return;
                default:
                    ((aie) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final n96 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final l96 c;
    public boolean d;

    public o96() {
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
    public final ia4 c(Class cls, t68 t68Var) {
        this.a.put(cls, t68Var);
        this.b.remove(cls);
        return this;
    }
}
