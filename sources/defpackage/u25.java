package defpackage;
public final class u25 {
    public static final u25 b = new u25(-1);
    public final int a;

    public u25(int i) {
        if (i != -1 && i <= 0) {
            zf6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
