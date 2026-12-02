package defpackage;
public final class l25 {
    public static final l25 b = new l25(-1);
    public final int a;

    public l25(int i) {
        if (i != -1 && i <= 0) {
            of6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
