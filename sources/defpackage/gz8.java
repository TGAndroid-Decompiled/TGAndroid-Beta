package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class gz8 implements r44 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public gz8(byte b) {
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
    public final r44 a(Class cls, et7 et7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, et7Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, et7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, et7Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        fz8 fz8Var = new fz8(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        et7 et7Var = (et7) hashMap2.get(obj.getClass());
        if (et7Var != null) {
            et7Var.a(obj, fz8Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public gz8(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
