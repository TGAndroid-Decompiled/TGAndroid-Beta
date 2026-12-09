package defpackage;
public final class e50 extends Exception {
    public final int a;
    public final boolean b;
    public final ur4 c;

    public e50(int i, ur4 ur4Var, boolean z) {
        super(op9.k(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = ur4Var;
    }
}
