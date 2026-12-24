package defpackage;
public final class ra5 {
    public static final ra5 b = new ra5(-1);
    public final int a;

    public ra5(int i) {
        if (i != -1 && i <= 0) {
            wo6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
