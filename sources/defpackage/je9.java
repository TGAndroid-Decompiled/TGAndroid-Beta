package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class je9 implements oa4 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public je9(byte b) {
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

    public final void a(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        ie9 ie9Var = new ie9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        y68 y68Var = (y68) hashMap2.get(obj.getClass());
        if (y68Var != null) {
            y68Var.a(obj, ie9Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    @Override
    public final oa4 c(Class cls, y68 y68Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, y68Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, y68Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, y68Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public je9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
