package defpackage;
public final class u10 extends Exception {
    public final int a;
    public final boolean b;

    public u10(int i, boolean z) {
        super(op9.k(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
