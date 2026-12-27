package defpackage;
public abstract class ub4 extends f23 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public ju e;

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
        ju juVar = this.e;
        if (juVar == null) {
            return false;
        }
        if (juVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = juVar.removeFirst();
        }
        qv3 qv3Var = (qv3) removeFirst;
        if (qv3Var == null) {
            return false;
        }
        qv3Var.run();
        return true;
    }

    public abstract void shutdown();
}
