package defpackage;
public final class qi9 {
    public static String a(vx4 vx4Var) {
        String obj = vx4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
