package defpackage;
public abstract class h74 extends tz2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public jt e;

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
        jt jtVar = this.e;
        if (jtVar == null) {
            return false;
        }
        if (jtVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = jtVar.removeFirst();
        }
        jr3 jr3Var = (jr3) removeFirst;
        if (jr3Var == null) {
            return false;
        }
        jr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
