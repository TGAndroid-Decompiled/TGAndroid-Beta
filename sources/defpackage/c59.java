package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class c59 implements y54 {
    public final HashMap a;
    public final HashMap b;

    public c59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final y54 a(Class cls, sy7 sy7Var) {
        this.a.put(cls, sy7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        b59 b59Var = new b59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        sy7 sy7Var = (sy7) hashMap2.get(obj.getClass());
        if (sy7Var != null) {
            sy7Var.a(obj, b59Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public c59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
