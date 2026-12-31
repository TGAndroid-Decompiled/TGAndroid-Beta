package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class t19 implements v44 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public t19(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 3:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
        }
    }

    @Override
    public final v44 a(Class cls, lw7 lw7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, lw7Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, lw7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, lw7Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        s19 s19Var = new s19(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        lw7 lw7Var = (lw7) hashMap2.get(obj.getClass());
        if (lw7Var != null) {
            lw7Var.a(obj, s19Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public t19(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
