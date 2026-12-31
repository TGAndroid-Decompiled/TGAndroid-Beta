package defpackage;
public final class u8h implements lw7 {
    public static final u8h a = new Object();
    public static final hd4 b = new hd4("logEventKey", c50.o(emg.j(yxg.class, new rwg(1))));
    public static final hd4 c = new hd4("eventCount", c50.o(emg.j(yxg.class, new rwg(2))));
    public static final hd4 d = new hd4("inferenceDurationStats", c50.o(emg.j(yxg.class, new rwg(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        a3h a3hVar = (a3h) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, a3hVar.a);
        mw7Var.a(c, a3hVar.b);
        mw7Var.a(d, a3hVar.c);
    }
}
