package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class g09 implements y34 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public g09(byte b) {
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
    public final y34 a(Class cls, cu7 cu7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, cu7Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, cu7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, cu7Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        f09 f09Var = new f09(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        cu7 cu7Var = (cu7) hashMap2.get(obj.getClass());
        if (cu7Var != null) {
            cu7Var.a(obj, f09Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public g09(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
