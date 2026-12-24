package defpackage;
public final class e55 {
    public static final e55 b = new e55(-1);
    public final int a;

    public e55(int i) {
        if (i != -1 && i <= 0) {
            vi6.i("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
