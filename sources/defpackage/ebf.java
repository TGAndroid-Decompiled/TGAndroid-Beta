package defpackage;
public abstract class ebf {
    public static void a(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            u5d.j(rw6.o("null value in entry: ", obj.toString(), "=null"));
            return;
        }
        u5d.j("null key in entry: null=".concat(String.valueOf(obj2)));
    }
}
