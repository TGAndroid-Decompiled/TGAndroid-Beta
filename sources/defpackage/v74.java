package defpackage;
public abstract class v74 extends d03 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public kt e;

    public final void g(boolean z) {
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

    public final void h(boolean z) {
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

    public abstract long i();

    public final boolean j() {
        Object removeFirst;
        kt ktVar = this.e;
        if (ktVar == null) {
            return false;
        }
        if (ktVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = ktVar.removeFirst();
        }
        ds3 ds3Var = (ds3) removeFirst;
        if (ds3Var == null) {
            return false;
        }
        ds3Var.run();
        return true;
    }

    public abstract void shutdown();
}
