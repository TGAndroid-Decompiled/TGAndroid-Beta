package defpackage;
public final class i20 extends Exception {
    public final int a;
    public final boolean b;

    public i20(int i, boolean z) {
        super(loa.k(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
