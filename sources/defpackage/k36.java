package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class k36 implements n64 {
    public static final h36 e = new h36((byte) 0);
    public static final i36 f = new lnc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((mnc) obj2).b((String) obj);
                    return;
                default:
                    ((mnc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final i36 g = new lnc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((mnc) obj2).b((String) obj);
                    return;
                default:
                    ((mnc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final j36 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final h36 c;
    public boolean d;

    public k36() {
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
    public final n64 a(Class cls, iz7 iz7Var) {
        this.a.put(cls, iz7Var);
        this.b.remove(cls);
        return this;
    }
}
