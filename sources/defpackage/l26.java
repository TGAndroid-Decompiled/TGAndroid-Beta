package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class l26 implements y54 {
    public static final i26 e = new i26((byte) 0);
    public static final j26 f = new plc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((qlc) obj2).b((String) obj);
                    return;
                default:
                    ((qlc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final j26 g = new plc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((qlc) obj2).b((String) obj);
                    return;
                default:
                    ((qlc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final k26 h = new Object();
    public final HashMap a;
    public final HashMap b;
    public final i26 c;
    public boolean d;

    public l26() {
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
    public final y54 a(Class cls, sy7 sy7Var) {
        this.a.put(cls, sy7Var);
        this.b.remove(cls);
        return this;
    }
}
