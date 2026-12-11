package defpackage;
public final class c90 implements fy7 {
    public static final c90 a = new Object();
    public static final be4 b = be4.c("eventType");
    public static final be4 c = be4.c("sessionData");
    public static final be4 d = be4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        mha mhaVar = (mha) obj;
        gy7 gy7Var = (gy7) obj2;
        mhaVar.getClass();
        gy7Var.a(b, r74.SESSION_START);
        gy7Var.a(c, mhaVar.a);
        gy7Var.a(d, mhaVar.b);
    }
}
