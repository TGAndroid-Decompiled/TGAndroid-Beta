package defpackage;
public final class g40 extends Exception {
    public final int a;
    public final boolean b;
    public final jq4 c;

    public g40(int i, jq4 jq4Var, boolean z) {
        super(jm9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = jq4Var;
    }
}
