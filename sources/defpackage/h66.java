package defpackage;

import java.util.logging.Logger;
public final class h66 {
    public final Object a;
    public final Object b;
    public volatile Object c;

    public h66(Class cls, byte b) {
        switch (b) {
            case 3:
                this.b = new Object();
                this.a = cls.getName();
                return;
            default:
                this.b = new Object();
                this.a = cls.getName();
                return;
        }
    }

    public final Logger a() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.b) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger((String) this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public final synchronized int[] b() {
        if (((int[]) this.c) == null) {
            this.c = ((es8) this.a).b(this);
        }
        return (int[]) this.c;
    }

    public final Logger c() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (((sa1) this.b)) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger((String) this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public h66(String str, gw8 gw8Var, nu4 nu4Var, sz2 sz2Var) {
        this.a = str;
        this.b = new Object();
    }

    public h66(int[] iArr, es8 es8Var) {
        this.b = iArr;
        this.a = es8Var;
    }
}
