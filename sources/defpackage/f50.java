package defpackage;
public final class f50 extends Exception {
    public final int a;
    public final boolean b;
    public final fs4 c;

    public f50(int i, fs4 fs4Var, boolean z) {
        super(ms9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = fs4Var;
    }
}
