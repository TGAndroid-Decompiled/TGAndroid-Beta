package defpackage;
public final class la5 {
    public static final la5 b = new la5(-1);
    public final int a;

    public la5(int i) {
        if (i != -1 && i <= 0) {
            po6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
