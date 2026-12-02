package defpackage;

import java.util.HashMap;
public final class hkd implements p54 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public hkd(byte b) {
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
    public final p54 a(Class cls, xv7 xv7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, xv7Var);
                hashMap.remove(cls);
                return this;
            case 1:
                hashMap2.put(cls, xv7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, xv7Var);
                hashMap.remove(cls);
                return this;
        }
    }
}
