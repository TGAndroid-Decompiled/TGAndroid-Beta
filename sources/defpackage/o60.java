package defpackage;
public final class o60 extends Exception {
    public final int a;
    public final boolean b;
    public final cx4 c;

    public o60(int i, cx4 cx4Var, boolean z) {
        super(ayb.i(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = cx4Var;
    }
}
