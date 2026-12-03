package defpackage;
public final class m25 {
    public static final m25 b = new m25(-1);
    public final int a;

    public m25(int i) {
        if (i != -1 && i <= 0) {
            pf6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
