package defpackage;
public final class e30 extends Exception {
    public final int a;
    public final boolean b;

    public e30(int i, boolean z) {
        super(bxb.i(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
