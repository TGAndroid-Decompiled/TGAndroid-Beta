package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class k19 implements u44 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public k19(byte b) {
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
    public final u44 a(Class cls, hv7 hv7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, hv7Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, hv7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, hv7Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        j19 j19Var = new j19(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        hv7 hv7Var = (hv7) hashMap2.get(obj.getClass());
        if (hv7Var != null) {
            hv7Var.a(obj, j19Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public k19(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
