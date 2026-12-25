package defpackage;
public final class pa5 {
    public static final pa5 b = new pa5(-1);
    public final int a;

    public pa5(int i) {
        if (i != -1 && i <= 0) {
            to6.k("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
