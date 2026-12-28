package defpackage;
public abstract class f84 extends kz2 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public vt e;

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
        vt vtVar = this.e;
        if (vtVar == null) {
            return false;
        }
        if (vtVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = vtVar.removeFirst();
        }
        ps3 ps3Var = (ps3) removeFirst;
        if (ps3Var == null) {
            return false;
        }
        ps3Var.run();
        return true;
    }

    public abstract void shutdown();
}
