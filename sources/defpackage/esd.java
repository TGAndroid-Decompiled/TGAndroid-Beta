package defpackage;
public abstract class esd {
    public static final ib4 a;
    public static final ib4[] b;

    static {
        ib4 ib4Var = new ib4("sms_code_autofill", 2L);
        ib4 ib4Var2 = new ib4("sms_code_browser", 2L);
        ib4 ib4Var3 = new ib4("sms_retrieve", 1L);
        a = ib4Var3;
        b = new ib4[]{ib4Var, ib4Var2, ib4Var3, new ib4("user_consent", 3L)};
    }
}
