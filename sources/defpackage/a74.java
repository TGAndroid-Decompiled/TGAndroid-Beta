package defpackage;
public abstract class a74 extends mz2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public xs e;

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
        xs xsVar = this.e;
        if (xsVar == null) {
            return false;
        }
        if (xsVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = xsVar.removeFirst();
        }
        cr3 cr3Var = (cr3) removeFirst;
        if (cr3Var == null) {
            return false;
        }
        cr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
