package defpackage;

import java.util.HashMap;
public final class ebg implements s64 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public ebg(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 2:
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
    public final s64 a(Class cls, mz7 mz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, mz7Var);
                hashMap.remove(cls);
                return this;
            case 1:
                hashMap2.put(cls, mz7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, mz7Var);
                hashMap.remove(cls);
                return this;
        }
    }
}
