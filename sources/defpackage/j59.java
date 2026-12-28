package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class j59 implements s64 {
    public final HashMap a;
    public final HashMap b;

    public j59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final s64 a(Class cls, mz7 mz7Var) {
        this.a.put(cls, mz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        i59 i59Var = new i59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        mz7 mz7Var = (mz7) hashMap2.get(obj.getClass());
        if (mz7Var != null) {
            mz7Var.a(obj, i59Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public j59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
