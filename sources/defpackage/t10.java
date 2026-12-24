package defpackage;
public final class t10 extends Exception {
    public final int a;
    public final boolean b;

    public t10(int i, boolean z) {
        super(nu9.k(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
