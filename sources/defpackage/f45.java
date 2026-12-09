package defpackage;
public final class f45 {
    public static final f45 b = new f45(-1);
    public final int a;

    public f45(int i) {
        if (i != -1 && i <= 0) {
            jh6.j("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
