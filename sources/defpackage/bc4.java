package defpackage;
public abstract class bc4 extends n23 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public lu e;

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
        lu luVar = this.e;
        if (luVar == null) {
            return false;
        }
        if (luVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = luVar.removeFirst();
        }
        wv3 wv3Var = (wv3) removeFirst;
        if (wv3Var == null) {
            return false;
        }
        wv3Var.run();
        return true;
    }

    public abstract void shutdown();
}
