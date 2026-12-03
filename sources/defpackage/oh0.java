package defpackage;
public abstract class oh0 implements eq6 {
    public final long a;
    public final long b;
    public long c;

    public oh0(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = j - 1;
    }

    public final void b() {
        long j = this.c;
        if (j >= this.a && j <= this.b) {
            return;
        }
        u95.m();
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
