package defpackage;
public abstract class ua4 extends l13 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public lt e;

    public final void h(boolean z) {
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

    public final void i(boolean z) {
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

    public abstract long k();

    public final boolean l() {
        Object removeFirst;
        lt ltVar = this.e;
        if (ltVar == null) {
            return false;
        }
        if (ltVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = ltVar.removeFirst();
        }
        pu3 pu3Var = (pu3) removeFirst;
        if (pu3Var == null) {
            return false;
        }
        pu3Var.run();
        return true;
    }

    public abstract void shutdown();
}
