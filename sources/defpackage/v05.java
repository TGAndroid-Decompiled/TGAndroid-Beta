package defpackage;
public final class v05 {
    public static final v05 b = new v05(-1);
    public final int a;

    public v05(int i) {
        if (i != -1 && i <= 0) {
            no5.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
