package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class i39 implements q54 {
    public final HashMap a;
    public final HashMap b;

    public i39() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final q54 a(Class cls, gx7 gx7Var) {
        this.a.put(cls, gx7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        h39 h39Var = new h39(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        gx7 gx7Var = (gx7) hashMap2.get(obj.getClass());
        if (gx7Var != null) {
            gx7Var.a(obj, h39Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public i39(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
