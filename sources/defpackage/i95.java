package defpackage;
public final class i95 {
    public static final i95 b = new i95(-1);
    public final int a;

    public i95(int i) {
        if (i != -1 && i <= 0) {
            nn6.k("height must be positive or -1");
            throw null;
        } else {
            this.a = i;
        }
    }
}
