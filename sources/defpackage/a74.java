package defpackage;
public abstract class a74 extends mz2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public ws e;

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
        ws wsVar = this.e;
        if (wsVar == null) {
            return false;
        }
        if (wsVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = wsVar.removeFirst();
        }
        br3 br3Var = (br3) removeFirst;
        if (br3Var == null) {
            return false;
        }
        br3Var.run();
        return true;
    }

    public abstract void shutdown();
}
