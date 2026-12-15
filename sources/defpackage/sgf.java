package defpackage;
public abstract class sgf {
    public static void a(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            xad.f(io4.x("null value in entry: ", obj.toString(), "=null"));
            return;
        }
        xad.f("null key in entry: null=".concat(String.valueOf(obj2)));
    }
}
