package defpackage;
public abstract class mj0 implements h07 {
    public final long a;
    public final long b;
    public long c;

    public mj0(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = j - 1;
    }

    public final void a() {
        long j = this.c;
        if (j >= this.a && j <= this.b) {
            return;
        }
        ff5.o();
    }

    @Override
    public final boolean next() {
        boolean z;
        long j = this.c + 1;
        this.c = j;
        if (j > this.b) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
