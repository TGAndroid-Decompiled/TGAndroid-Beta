package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class t59 implements k64 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public t59(byte b) {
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
    public final k64 a(Class cls, cz7 cz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, cz7Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, cz7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, cz7Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        s59 s59Var = new s59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        cz7 cz7Var = (cz7) hashMap2.get(obj.getClass());
        if (cz7Var != null) {
            cz7Var.a(obj, s59Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public t59(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
