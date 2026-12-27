package defpackage;
public final class c30 extends Exception {
    public final int a;
    public final boolean b;

    public c30(int i, boolean z) {
        super(ayb.i(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
