package defpackage;
public final class r15 {
    public static final r15 b = new r15(-1);
    public final int a;

    public r15(int i) {
        if (i != -1 && i <= 0) {
            ue6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
