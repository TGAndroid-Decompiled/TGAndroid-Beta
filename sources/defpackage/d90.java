package defpackage;
public final class d90 implements cz7 {
    public static final d90 a = new Object();
    public static final pe4 b = pe4.c("eventType");
    public static final pe4 c = pe4.c("sessionData");
    public static final pe4 d = pe4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        wia wiaVar = (wia) obj;
        dz7 dz7Var = (dz7) obj2;
        wiaVar.getClass();
        dz7Var.a(b, f84.SESSION_START);
        dz7Var.a(c, wiaVar.a);
        dz7Var.a(d, wiaVar.b);
    }
}
