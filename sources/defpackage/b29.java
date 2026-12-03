package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class b29 implements q54 {
    public final HashMap a;
    public final HashMap b;

    public b29() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final q54 a(Class cls, xv7 xv7Var) {
        this.a.put(cls, xv7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        a29 a29Var = new a29(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        xv7 xv7Var = (xv7) hashMap2.get(obj.getClass());
        if (xv7Var != null) {
            xv7Var.a(obj, a29Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public b29(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
