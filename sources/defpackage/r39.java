package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class r39 implements u54 {
    public final HashMap a;
    public final HashMap b;

    public r39() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final u54 a(Class cls, nx7 nx7Var) {
        this.a.put(cls, nx7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        q39 q39Var = new q39(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        nx7 nx7Var = (nx7) hashMap2.get(obj.getClass());
        if (nx7Var != null) {
            nx7Var.a(obj, q39Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public r39(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
