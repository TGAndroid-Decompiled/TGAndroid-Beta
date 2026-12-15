package defpackage;
public final class f50 extends Exception {
    public final int a;
    public final boolean b;
    public final hs4 c;

    public f50(int i, hs4 hs4Var, boolean z) {
        super(ps9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = hs4Var;
    }
}
