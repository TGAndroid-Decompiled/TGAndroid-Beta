package defpackage;
public final class l00 extends Exception {
    public final int a;
    public final boolean b;

    public l00(int i, boolean z) {
        super(jl9.j(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
