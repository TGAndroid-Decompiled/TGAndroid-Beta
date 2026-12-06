package defpackage;
public final class a35 {
    public static final a35 b = new a35(-1);
    public final int a;

    public a35(int i) {
        if (i != -1 && i <= 0) {
            eg6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
