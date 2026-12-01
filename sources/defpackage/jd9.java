package defpackage;
public final class jd9 {
    public static String a(qu4 qu4Var) {
        String obj = qu4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
