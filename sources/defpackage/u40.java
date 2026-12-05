package defpackage;
public final class u40 extends Exception {
    public final int a;
    public final boolean b;
    public final mr4 c;

    public u40(int i, mr4 mr4Var, boolean z) {
        super(io9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = mr4Var;
    }
}
