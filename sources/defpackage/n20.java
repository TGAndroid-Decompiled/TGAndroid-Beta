package defpackage;
public final class n20 extends Exception {
    public final int a;
    public final boolean b;

    public n20(int i, boolean z) {
        super(emb.j(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
