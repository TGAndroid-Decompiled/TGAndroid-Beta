package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class r49 implements w54 {
    public final HashMap a;
    public final HashMap b;

    public r49() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final w54 a(Class cls, fy7 fy7Var) {
        this.a.put(cls, fy7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        q49 q49Var = new q49(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        fy7 fy7Var = (fy7) hashMap2.get(obj.getClass());
        if (fy7Var != null) {
            fy7Var.a(obj, q49Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public r49(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
