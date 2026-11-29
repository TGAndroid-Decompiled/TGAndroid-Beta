package defpackage;

import java.util.logging.Logger;
public final class g46 {
    public final Object a;
    public final Object b;
    public volatile Object c;

    public g46(Class cls, byte b) {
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
            this.c = ((lp8) this.a).b(this);
        }
        return (int[]) this.c;
    }

    public final Logger c() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (((ta1) this.b)) {
            Logger logger2 = (Logger) this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger((String) this.a);
            this.c = logger3;
            return logger3;
        }
    }

    public g46(String str, ha9 ha9Var, ws4 ws4Var, az2 az2Var) {
        this.a = str;
        this.b = new Object();
    }

    public g46(int[] iArr, lp8 lp8Var) {
        this.b = iArr;
        this.a = lp8Var;
    }
}
