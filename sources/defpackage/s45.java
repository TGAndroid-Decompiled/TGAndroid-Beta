package defpackage;
public final class s45 {
    public static final s45 b = new s45(-1);
    public final int a;

    public s45(int i) {
        if (i != -1 && i <= 0) {
            gi6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
