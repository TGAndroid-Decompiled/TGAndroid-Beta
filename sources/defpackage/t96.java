package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class t96 implements ma4 {
    public static final q96 e = new q96((byte) 0);
    public static final r96 f = new lxc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((mxc) obj2).b((String) obj);
                    return;
                default:
                    ((mxc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final r96 h = new lxc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((mxc) obj2).b((String) obj);
                    return;
                default:
                    ((mxc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final s96 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final q96 c;
    public boolean d;

    public t96() {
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
    public final ma4 c(Class cls, k68 k68Var) {
        this.a.put(cls, k68Var);
        this.b.remove(cls);
        return this;
    }
}
