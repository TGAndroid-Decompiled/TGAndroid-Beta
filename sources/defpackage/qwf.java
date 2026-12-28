package defpackage;
public final class qwf {
    public static void b(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void c(String str) {
        throw new UnsupportedOperationException(str);
    }
}
