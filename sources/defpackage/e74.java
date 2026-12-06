package defpackage;
public abstract class e74 extends rz2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public ct e;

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
        ct ctVar = this.e;
        if (ctVar == null) {
            return false;
        }
        if (ctVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = ctVar.removeFirst();
        }
        hr3 hr3Var = (hr3) removeFirst;
        if (hr3Var == null) {
            return false;
        }
        hr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
