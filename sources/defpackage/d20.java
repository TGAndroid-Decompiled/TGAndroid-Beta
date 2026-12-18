package defpackage;
public final class d20 extends Exception {
    public final int a;
    public final boolean b;

    public d20(int i, boolean z) {
        super(le9.l(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
