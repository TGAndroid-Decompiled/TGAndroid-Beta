package defpackage;
public final class j10 extends Exception {
    public final int a;
    public final boolean b;

    public j10(int i, boolean z) {
        super(dn9.k(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
