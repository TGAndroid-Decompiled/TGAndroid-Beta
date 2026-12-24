package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class t79 implements l64 {
    public final HashMap a;
    public final HashMap b;

    public t79() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final l64 a(Class cls, m08 m08Var) {
        this.a.put(cls, m08Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        s79 s79Var = new s79(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        m08 m08Var = (m08) hashMap2.get(obj.getClass());
        if (m08Var != null) {
            m08Var.a(obj, s79Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public t79(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
