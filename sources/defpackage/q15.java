package defpackage;
public final class q15 {
    public static final q15 b = new q15(-1);
    public final int a;

    public q15(int i) {
        if (i != -1 && i <= 0) {
            te6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
