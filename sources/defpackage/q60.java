package defpackage;
public final class q60 extends Exception {
    public final int a;
    public final boolean b;
    public final ix4 c;

    public q60(int i, ix4 ix4Var, boolean z) {
        super(dg9.m(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = ix4Var;
    }
}
