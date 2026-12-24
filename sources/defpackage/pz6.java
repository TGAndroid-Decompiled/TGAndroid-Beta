package defpackage;
public final class pz6 {
    public String a;
    public long b;
    public boolean c;
    public float d = 0.0f;
    public float e = 1.0f;

    public final String toString() {
        return "@" + this.a + "\n0\n0\n" + this.b + "\n" + (this.c ? 1 : 0) + ";" + this.d + ";" + this.e + "\n0";
    }
}
