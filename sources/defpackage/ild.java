package defpackage;
public final class ild {
    public static void b(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void c(String str) {
        throw new NullPointerException(str);
    }
}
