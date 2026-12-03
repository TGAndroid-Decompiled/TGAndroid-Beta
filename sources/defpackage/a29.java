package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class a29 implements p54 {
    public final HashMap a;
    public final HashMap b;

    public a29() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final p54 a(Class cls, wv7 wv7Var) {
        this.a.put(cls, wv7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        z19 z19Var = new z19(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        wv7 wv7Var = (wv7) hashMap2.get(obj.getClass());
        if (wv7Var != null) {
            wv7Var.a(obj, z19Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public a29(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
