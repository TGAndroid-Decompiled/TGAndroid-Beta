package defpackage;
public final class k65 {
    public static final k65 b = new k65(-1);
    public final int a;

    public k65(int i) {
        if (i != -1 && i <= 0) {
            ej6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
