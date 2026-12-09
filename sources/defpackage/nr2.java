package defpackage;
public final class nr2 extends pr2 {
    public static pr2 f(int i) {
        if (i < 0) {
            return pr2.b;
        }
        if (i > 0) {
            return pr2.c;
        }
        return pr2.a;
    }
}
