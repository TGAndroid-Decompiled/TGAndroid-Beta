package defpackage;
public abstract class f64 extends ty2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public js e;

    public final void f(boolean z) {
        long j;
        long j2 = this.c;
        if (z) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        long j3 = j2 - j;
        this.c = j3;
        if (j3 <= 0 && this.d) {
            shutdown();
        }
    }

    public final void g(boolean z) {
        long j;
        long j2 = this.c;
        if (z) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        this.c = j + j2;
        if (!z) {
            this.d = true;
        }
    }

    public abstract long h();

    public final boolean i() {
        Object removeFirst;
        js jsVar = this.e;
        if (jsVar == null) {
            return false;
        }
        if (jsVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = jsVar.removeFirst();
        }
        gq3 gq3Var = (gq3) removeFirst;
        if (gq3Var == null) {
            return false;
        }
        gq3Var.run();
        return true;
    }

    public abstract void shutdown();
}
