package defpackage;
public final class j65 {
    public static final j65 b = new j65(-1);
    public final int a;

    public j65(int i) {
        if (i != -1 && i <= 0) {
            ji6.l("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
