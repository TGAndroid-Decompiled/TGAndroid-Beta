package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class b79 implements t64 {
    public final HashMap a;
    public final HashMap b;

    public b79() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final t64 a(Class cls, s08 s08Var) {
        this.a.put(cls, s08Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        a79 a79Var = new a79(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        s08 s08Var = (s08) hashMap2.get(obj.getClass());
        if (s08Var != null) {
            s08Var.a(obj, a79Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public b79(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
