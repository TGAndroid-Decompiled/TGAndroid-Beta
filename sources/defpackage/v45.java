package defpackage;
public final class v45 {
    public static final v45 b = new v45(-1);
    public final int a;

    public v45(int i) {
        if (i != -1 && i <= 0) {
            ji6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
