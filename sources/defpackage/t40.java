package defpackage;
public final class t40 extends Exception {
    public final int a;
    public final boolean b;
    public final dr4 c;

    public t40(int i, dr4 dr4Var, boolean z) {
        super(dn9.k(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = dr4Var;
    }
}
