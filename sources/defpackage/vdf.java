package defpackage;
public abstract class vdf {
    public static void a(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            b8d.i(wx6.o("null value in entry: ", obj.toString(), "=null"));
            return;
        }
        b8d.i("null key in entry: null=".concat(String.valueOf(obj2)));
    }
}
