package defpackage;
public final class k25 {
    public static final k25 b = new k25(-1);
    public final int a;

    public k25(int i) {
        if (i != -1 && i <= 0) {
            nf6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
