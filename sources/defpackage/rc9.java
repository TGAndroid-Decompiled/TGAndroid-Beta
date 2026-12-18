package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class rc9 implements h94 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public rc9(byte b) {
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
    public final h94 a(Class cls, j58 j58Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, j58Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, j58Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, j58Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        qc9 qc9Var = new qc9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        j58 j58Var = (j58) hashMap2.get(obj.getClass());
        if (j58Var != null) {
            j58Var.a(obj, qc9Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public rc9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
