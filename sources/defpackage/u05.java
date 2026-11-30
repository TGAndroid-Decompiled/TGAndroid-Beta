package defpackage;
public final class u05 {
    public static final u05 b = new u05(-1);
    public final int a;

    public u05(int i) {
        if (i != -1 && i <= 0) {
            wd6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
