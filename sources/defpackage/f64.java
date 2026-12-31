package defpackage;
public abstract class f64 extends xx2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public wt e;

    public final void i(boolean z) {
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

    public final void j(boolean z) {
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

    public abstract long l();

    public final boolean m() {
        Object removeFirst;
        wt wtVar = this.e;
        if (wtVar == null) {
            return false;
        }
        if (wtVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = wtVar.removeFirst();
        }
        ar3 ar3Var = (ar3) removeFirst;
        if (ar3Var == null) {
            return false;
        }
        ar3Var.run();
        return true;
    }

    public abstract void shutdown();
}
