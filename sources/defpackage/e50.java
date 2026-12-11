package defpackage;
public final class e50 extends Exception {
    public final int a;
    public final boolean b;
    public final sr4 c;

    public e50(int i, sr4 sr4Var, boolean z) {
        super(gp9.k(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = sr4Var;
    }
}
