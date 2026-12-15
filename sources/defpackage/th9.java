package defpackage;
public final class th9 {
    public static String a(rw4 rw4Var) {
        String obj = rw4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
